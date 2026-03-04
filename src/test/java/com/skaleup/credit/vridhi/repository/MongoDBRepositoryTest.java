package com.skaleup.credit.vridhi.repository;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.mongodb.core.MongoOperations;

import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.DdeFieldsBean;

@ExtendWith(MockitoExtension.class)
public class MongoDBRepositoryTest {

	@InjectMocks
	MongoDBRepository mongoDBRepository;

	@Mock
	BFLLoggerUtilExt logger;

	@BeforeEach
	public void setup() {
		MockitoAnnotations.initMocks(this);
	}

	@Test
	public void insertMongoDBTest() {
		MongoOperations mongoTemplate = Mockito.mock(MongoOperations.class);
		Mockito.when(mongoTemplate.save(Mockito.any(), Mockito.anyString())).thenReturn(new Object());
		mongoDBRepository.insertMongoDB(mongoTemplate, new Object(), "ambit");
	}

	//@Test
	public void insertMongoDBTest_failure() {
		MongoOperations mongoTemplate = null;
		assertThrows(Exception.class, () -> {
			mongoDBRepository.insertMongoDB(mongoTemplate, new Object(), "ambit");
		});
	}

	@Test
	public void fetchObjectTest() {
		MongoOperations mongoTemplate = Mockito.mock(MongoOperations.class);
		mongoDBRepository.fetchObject(mongoTemplate, 123L, "ambit");
	}

	@Test
	public void fetchObjectTest_failure() {
		MongoOperations mongoTemplate = null;
		assertThrows(Exception.class, () -> {
			mongoDBRepository.fetchObject(mongoTemplate, 123L, "ambit");

		});
	}

	@Test
	public void fetchObjectByDisbursementRefIdTest() {
		MongoOperations mongoTemplate = Mockito.mock(MongoOperations.class);
		mongoDBRepository.fetchObjectByApplicationId(mongoTemplate, "123", "ambit");
	}

	@Test
	public void fetchObjectByDisbursementRefIdTest_failure() {
		MongoOperations mongoTemplate = null;
		assertThrows(Exception.class, () -> {
			mongoDBRepository.fetchObjectByApplicationId(mongoTemplate, "123", "ambit");
		});
	}
	
	@Test
	public void fetchObjectByApplicationIdAndLosIdentifierAndLmsApiNameTest() {
		MongoOperations mongoTemplate = Mockito.mock(MongoOperations.class);
		mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName(mongoTemplate, "123", "PERSONAL INSURANCE API", "123", "vridhi");
	}
	
	@Test
	public void fetchObjectByApplicationIdAndLosIdentifierAndLmsApiNameTest_failure() {
		MongoOperations mongoTemplate = null;
		assertThrows(Exception.class, () -> {
			mongoDBRepository.fetchObjectByApplicationIdAndLosIdentifierAndLmsApiName(mongoTemplate, "123", "PERSONAL INSURANCE API", "123", "vridhi");
		});
	}
	
	@Test
	public void fetchObjectByApplicationIdAndLmsApiNameTest() {
		MongoOperations mongoTemplate = Mockito.mock(MongoOperations.class);
		mongoDBRepository.fetchObjectByApplicationIdAndLmsApiName(mongoTemplate, "123", "PERSONAL INSURANCE API", "123");
	}
	
	@Test
	public void fetchObjectByApplicationIdAndLmsApiNameTest_failure() {
		MongoOperations mongoTemplate = null;
		assertThrows(Exception.class, () -> {
			mongoDBRepository.fetchObjectByApplicationIdAndLmsApiName(mongoTemplate, "PERSONAL INSURANCE API", "123", "vridhi");
		});
	}
	
	@Test
	public void fetchMultipleObjectFromMongoTest() {
		MongoOperations mongoTemplate = Mockito.mock(MongoOperations.class);
		List<String> list = new ArrayList<>();
		list.add("123");
		mongoDBRepository.fetchMultipleObjectFromMongo(mongoTemplate, list, "vridhi");
	}

	@Test
	public void fetchMultipleObjectFromMongoTest_failure() {
		MongoOperations mongoTemplate = null;
		assertThrows(Exception.class, () -> {
			mongoDBRepository.fetchMultipleObjectFromMongo(mongoTemplate, null, "vridhi");
		});
	}

	@Test
	public void insertMultipleMongoDBTest() {
		MongoOperations mongoTemplate = Mockito.mock(MongoOperations.class);
		List<DdeFieldsBean> list = new ArrayList<>();
		mongoDBRepository.insertMultipleMongoDB(mongoTemplate, list, "vridhi");
	}

	@Test
	public void insertMultipleMongoDBTest_failure() {
		MongoOperations mongoTemplate = null;
		assertThrows(Exception.class, () -> {
			mongoDBRepository.insertMultipleMongoDB(mongoTemplate, null, "vridhi");
		});
	}
	
	@Test
	public void fetchSingleObjectFromMongoTest() {
		MongoOperations mongoTemplate = Mockito.mock(MongoOperations.class);
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("ancd", 1);
		mongoDBRepository.fetchSingleObjectFromMongo(mongoTemplate, params, "123");
	}

	@Test
	public void fetchSingleObjectFromMongoTest_failure() {
		MongoOperations mongoTemplate = null;
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("ancd", 1);
		assertThrows(Exception.class, () -> {
			mongoDBRepository.fetchSingleObjectFromMongo(mongoTemplate, params, "vridhi");
		});
	}

	@Test
	public void fetchObjectFromPdeByApplicationIdTest() {
		MongoOperations mongoTemplate = Mockito.mock(MongoOperations.class);
		mongoDBRepository.fetchObjectFromPdeByApplicationId(mongoTemplate, "123", "123");
	}

	@Test
	public void fetchObjectFromPdeByApplicationIdTest_failure() {
		MongoOperations mongoTemplate = null;
		assertThrows(Exception.class, () -> {
			mongoDBRepository.fetchObjectFromPdeByApplicationId(mongoTemplate, "PERSONAL INSURANCE API", "vridhi");
		});
	}

	@Test
	public void fetchObjectByDDETest() {
		MongoOperations mongoTemplate = Mockito.mock(MongoOperations.class);
		mongoDBRepository.fetchObjectByDDE(mongoTemplate, "123", "PERSONAL INSURANCE API", "123");
	}

	@Test
	public void fetchObjectByDDETest_failure() {
		MongoOperations mongoTemplate = null;
		assertThrows(Exception.class, () -> {
			mongoDBRepository.fetchObjectByDDE(mongoTemplate, "PERSONAL INSURANCE API", "123", "vridhi");
		});
	}
	
	@Test
	public void fetchImdObjectByApplicationIdAndReceiptNo() {
		MongoOperations mongoTemplate = Mockito.mock(MongoOperations.class);
		mongoDBRepository.fetchImdObjectByApplicationIdAndReceiptNo(mongoTemplate, "1", "1234", "vridhi");
	}
	
	@Test
	public void fetchImdObjectByApplicationIdAndReceiptNo_failure() {
		MongoOperations mongoTemplate = null;
		assertThrows(Exception.class, () -> {
			mongoDBRepository.fetchImdObjectByApplicationIdAndReceiptNo(mongoTemplate, "1", "1234", "vridhi");
		});
	}
}
