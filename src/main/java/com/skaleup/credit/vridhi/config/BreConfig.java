package com.skaleup.credit.vridhi.config;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

import org.kie.api.KieServices;
import org.kie.api.builder.KieBuilder;
import org.kie.api.builder.KieFileSystem;
import org.kie.api.builder.KieModule;
import org.kie.api.builder.KieRepository;
import org.kie.api.builder.ReleaseId;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.kie.internal.io.ResourceFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import com.finservmarkets.b2b.platform.loging.BFLLoggerComponent;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.helper.AmazonS3Helper;

@EnableScheduling
@Configuration
@RefreshScope
public class BreConfig {
	
	@Autowired
	private BFLLoggerUtilExt logger;

	@Value("${awsPresignedUrlFOIR}")
	String awsPresignedUrlFoir;
	
	@Value("${awsPresignedUrlLTV}")
	String awsPresignedUrlLTV;
	
	@Value("${awsPresignedUrlLCR}")
	String awsPresignedUrlLCR;
	
	
	@Autowired
	private AmazonS3Helper amazonS3Helper;
	
	private KieServices kieServices = KieServices.Factory.get();
	
	private static final String CLASSNAME = BreConfig.class.getCanonicalName();
	
	@Cacheable("foirFileCache")
    public byte[] fetchFOIRFileFromS3() throws IOException {
        logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,"Fetching FOIR Rule Files from S3.");
        URL url = amazonS3Helper.generateUrl(awsPresignedUrlFoir);
		URLConnection urlConnection = url.openConnection();	
	    InputStream inputStream = urlConnection.getInputStream();
	    return inputStream.readAllBytes();
        
    }
	@Cacheable("ltvFileCache")
    public byte[] fetchLTVFileFromS3() throws IOException {
        logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,"Fetching LTV Rule Files from S3.");
        URL url = amazonS3Helper.generateUrl(awsPresignedUrlLTV);
		URLConnection urlConnection = url.openConnection();	
	    InputStream inputStream = urlConnection.getInputStream();
	    return inputStream.readAllBytes();
        
    }
	@Cacheable("lcrFileCache")
    public byte[] fetchLCRFileFromS3() throws IOException {
        logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,"Fetching LCR Rule Files from S3.");
        URL url = amazonS3Helper.generateUrl(awsPresignedUrlLCR);
		URLConnection urlConnection = url.openConnection();	
	    InputStream inputStream = urlConnection.getInputStream();
	    return inputStream.readAllBytes();
        
    }

	private KieFileSystem getKieFileSystem(byte[] fileContentFoir,byte[] fileContentLTV,byte[] fileContentLCR) throws IOException {

		KieFileSystem kieFileSystem = kieServices.newKieFileSystem();
        // Create a ByteArrayInputStream from the byte array and write to KieFileSystem
        InputStream byteArrayInputStreamFoir = new ByteArrayInputStream(fileContentFoir);
        InputStream byteArrayInputStreamLTV = new ByteArrayInputStream(fileContentLTV);
        InputStream byteArrayInputStreamLCR = new ByteArrayInputStream(fileContentLCR);
        kieFileSystem.write("src/main/resources/FOIR.drl.xls",ResourceFactory.newInputStreamResource(byteArrayInputStreamFoir));
        kieFileSystem.write("src/main/resources/LTV.drl.xls",ResourceFactory.newInputStreamResource(byteArrayInputStreamLTV));
        kieFileSystem.write("src/main/resources/LCR.drl.xls",ResourceFactory.newInputStreamResource(byteArrayInputStreamLCR));
        return kieFileSystem;
	}

	@Bean
    public KieContainer getKieContainer() throws IOException {
        getKieRepository();
        byte[] fileContentFoir = fetchFOIRFileFromS3(); // Get file content as byte array
        byte[] fileContentLTV = fetchLTVFileFromS3(); 
        byte[] fileContentLCR = fetchLCRFileFromS3(); 
        KieBuilder kb = kieServices.newKieBuilder(getKieFileSystem(fileContentFoir,fileContentLTV,fileContentLCR));
        kb.buildAll();
        KieModule kieModule = kb.getKieModule();
        logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,"KieContainer created.");
        return kieServices.newKieContainer(kieModule.getReleaseId());
    }

	private void getKieRepository() {
		final KieRepository kieRepository = kieServices.getRepository();
		kieRepository.addKieModule(new KieModule() {
			public ReleaseId getReleaseId() {
				return kieRepository.getDefaultReleaseId();
			}
		});
	}

	@Bean
	public KieSession getKieSession() throws IOException {
        logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,"KieSession created.");
		return getKieContainer().newKieSession();

	}
	
	@Caching(evict = {
	        @CacheEvict(value = "foirFileCache", allEntries = true),
	        @CacheEvict(value = "ltvFileCache", allEntries = true),
	        @CacheEvict(value = "lcrFileCache", allEntries = true),
	    })
    @Scheduled(cron = "0 0 0 * * ?") // Every day at midnight
    public void refreshCache() throws IOException {
//        System.out.println("Refreshing FOIR.drl.xls cache...");
        logger.debug(CLASSNAME, BFLLoggerComponent.SERVICE,"Refreshing BRE rules file cache.");
        fetchFOIRFileFromS3(); // Trigger cache refresh
        fetchLTVFileFromS3();
        fetchLCRFileFromS3();
    }
	

}
