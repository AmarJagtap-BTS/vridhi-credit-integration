package com.skaleup.credit.vridhi.helper;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.any;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;

import com.finservmarkets.b2b.platform.loging.BFLLoggerUtilExt;
import com.skaleup.credit.vridhi.bean.VridhiIntegrationServiceException;
import com.skaleup.credit.vridhi.bean.dialer.GenerateTokenResponse;

@ExtendWith(MockitoExtension.class)
public class DialerInegrationUtiltyTest {

	@InjectMocks
	private DialerInegrationUtilty dialerInegrationUtilty;

	@Mock
	private BFLLoggerUtilExt logger;

	@Mock
	private ApiCallHelper apiCallHelper;

	@BeforeEach
	public void setup() {
		ReflectionTestUtils.setField(dialerInegrationUtilty, "generateTokenUrl",
				"https://api-smartflo.tatateleservices.com/v1/auth/login");
		ReflectionTestUtils.setField(dialerInegrationUtilty, "generateTokenEmail", "test@email.com");
		ReflectionTestUtils.setField(dialerInegrationUtilty, "generateTokenPassword", "test");
	}

	@Test
	@SuppressWarnings({ "unchecked", "rawtypes" })
	void test_generateToken_Success() {
		GenerateTokenResponse generateTokenResponse = new GenerateTokenResponse().setSuccess(Boolean.TRUE)
				.setAccessToken("test");
		Mockito.when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any()))
				.thenReturn(new ResponseEntity(generateTokenResponse, HttpStatus.OK));
		assertNotNull(dialerInegrationUtilty.generateToken());
	}

	@Test
	void test_generateToken_Exception() {
		Mockito.when(apiCallHelper.invokeRestEndpoint(any(), any(), any(), any(), any(), any()))
				.thenThrow(new VridhiIntegrationServiceException());
		assertThrows(VridhiIntegrationServiceException.class, () -> dialerInegrationUtilty.generateToken());
	}

}
