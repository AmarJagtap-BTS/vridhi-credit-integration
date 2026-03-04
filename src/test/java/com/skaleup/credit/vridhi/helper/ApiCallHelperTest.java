package com.skaleup.credit.vridhi.helper;

import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.bajaj.bfsd.security.beans.CustomDefaultHeaders;
import com.finservmarkets.b2b.platform.loging.BFLLoggerUtil;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;

@ExtendWith(MockitoExtension.class)
public class ApiCallHelperTest {

        @Mock
        private RestTemplate restTemplate;

        @Mock
        private HttpHeaders header;

        @InjectMocks
        private ApiCallHelper apiCallHelper;

        @Mock
        private BFLLoggerUtil logger;

        @Mock
        private CustomDefaultHeaders customHeaders;

        @Mock
        private Environment env;

        private String err = "error";

        @Before
        public void setUp() {
            MockitoAnnotations.openMocks(this);
        }

        @Test
        public void testInvokeRestEndpoint_withParams() {
            when(restTemplate.exchange(Mockito.anyString(), Mockito.eq(HttpMethod.POST), Mockito.any(),
                    Mockito.eq(Object.class), Mockito.eq(new HashMap<>()))).thenReturn(new ResponseEntity(HttpStatus.OK));
            apiCallHelper.invokeRestEndpoint(HttpMethod.POST, "", Object.class, new HashMap<>(), "",
                    new HttpHeaders());
        }

        @Test
        public void testInvokeRestEndpoint_withoutParams() {
            when(restTemplate.exchange(Mockito.anyString(), Mockito.eq(HttpMethod.GET), Mockito.any(),
                    Mockito.eq(Object.class))).thenReturn(new ResponseEntity(HttpStatus.OK));
            apiCallHelper.invokeRestEndpoint(HttpMethod.GET, "", Object.class, null, "", new HttpHeaders());
        }

//        @Test
        public void testInvokeRestEndpoint_ex1() throws Exception{
            when(restTemplate.exchange(Mockito.anyString(), Mockito.eq(HttpMethod.POST), Mockito.any(),
                    Mockito.eq(Object.class)))
                    .thenThrow(new HttpClientErrorException(HttpStatus.INTERNAL_SERVER_ERROR, "", err.getBytes(), null));
            apiCallHelper.invokeRestEndpoint(HttpMethod.POST, "", Object.class, null, "", new HttpHeaders());
        }

//        @Test
        public void testInvokeRestEndpoint_ex2() throws Exception{
            when(restTemplate.exchange(Mockito.anyString(), Mockito.eq(HttpMethod.POST), Mockito.any(),
                    Mockito.eq(Object.class)))
                    .thenThrow(new HttpStatusCodeException(HttpStatus.INTERNAL_SERVER_ERROR, "", err.getBytes(), null) {
                    });
            apiCallHelper.invokeRestEndpoint(HttpMethod.POST, "", Object.class, null, "", new HttpHeaders());
        }

//        @Test
        public void testInvokeRestEndpoint_ex3() throws Exception{
            when(restTemplate.exchange(Mockito.anyString(), Mockito.eq(HttpMethod.POST), Mockito.any(),
                    Mockito.eq(Object.class))).thenThrow(new RestClientException(err, new Exception()));
            apiCallHelper.invokeRestEndpoint(HttpMethod.POST, "", Object.class, null, "", new HttpHeaders());
        }

        public void testInvokeRestEndpoint_ex4() throws VridhiIntegrationServiceException{
            when(restTemplate.exchange(Mockito.anyString(), Mockito.eq(HttpMethod.GET), Mockito.any(),
                    Mockito.eq(Object.class))).thenReturn(null);
            apiCallHelper.invokeRestEndpoint(HttpMethod.GET, "", Object.class, null, "", new HttpHeaders());
        }

        public void testInvokeRestEndpoint_406() throws VridhiIntegrationServiceException{
            when(restTemplate.exchange(Mockito.anyString(), Mockito.eq(HttpMethod.POST), Mockito.any(),
                    Mockito.eq(Object.class)))
                    .thenThrow(new HttpClientErrorException(HttpStatus.NOT_ACCEPTABLE, "", err.getBytes(), null));
            apiCallHelper.invokeRestEndpoint(HttpMethod.POST, "", Object.class, null, "", new HttpHeaders());
        }

        public void testInvokeRestEndpoint_404() throws VridhiIntegrationServiceException{
            when(restTemplate.exchange(Mockito.anyString(), Mockito.eq(HttpMethod.POST), Mockito.any(),
                    Mockito.eq(Object.class)))
                    .thenThrow(new HttpClientErrorException(HttpStatus.NOT_FOUND, "", err.getBytes(), null));
            apiCallHelper.invokeRestEndpoint(HttpMethod.POST, "", Object.class, null, "", new HttpHeaders());
        }

        public void testInvokeRestEndpoint_BadRequest() throws VridhiIntegrationServiceException{
            when(restTemplate.exchange(Mockito.anyString(), Mockito.eq(HttpMethod.POST), Mockito.any(),
                    Mockito.eq(Object.class)))
                    .thenThrow(new HttpClientErrorException(HttpStatus.BAD_REQUEST, "", err.getBytes(), null));
            apiCallHelper.invokeRestEndpoint(HttpMethod.POST, "", Object.class, null, "", new HttpHeaders());
        }

        public void testInvokeRestEndpoint_422() throws VridhiIntegrationServiceException{
            when(restTemplate.exchange(Mockito.anyString(), Mockito.eq(HttpMethod.POST), Mockito.any(),
                    Mockito.eq(Object.class)))
                    .thenThrow(new HttpClientErrorException(HttpStatus.UNPROCESSABLE_ENTITY, "", err.getBytes(), null));
            apiCallHelper.invokeRestEndpoint(HttpMethod.POST, "", Object.class, null, "", new HttpHeaders());
        }

        @Test
        public void testInvokeRestEndpoint_409() throws VridhiIntegrationServiceException{
            when(restTemplate.exchange(Mockito.anyString(), Mockito.eq(HttpMethod.POST), Mockito.any(),
                    Mockito.eq(Object.class), Mockito.eq(new HashMap<>())))
                    .thenReturn(new ResponseEntity("{\"errCode\":\"code\", \"errorMessage\":\"message\"}",
                            HttpStatus.CONFLICT));
            apiCallHelper.invokeRestEndpoint(HttpMethod.POST, "", Object.class, new HashMap<>(), "",
                    new HttpHeaders());
        }
}
