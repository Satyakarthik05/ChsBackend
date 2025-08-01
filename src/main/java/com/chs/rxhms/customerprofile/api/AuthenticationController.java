package com.chs.rxhms.customerprofile.api;

import org.chsframework.core.commons.APIResponse;
import org.chsframework.core.commons.util.GenericResponseUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthenticationController extends GenericResponseUtil {

	/**
	 * Check Mobile Number Exist or Not
	 * 
	 * @param mobileNumber
	 * @return true of the mobile number is already exist. Otherwise false
	 * 
	 */
	@GetMapping(value = "/mob-is-exist")
	public ResponseEntity<APIResponse<Boolean>> mobileIsExist(@RequestParam String mobileNumber) {
		Boolean isExist = Boolean.FALSE;
//		try {
//			isExist = userService.mobileIsExist(mobileNumber);
//		} catch(ChsCoreException exception) {
//			return buildResponseEntityForCrash(new ApiError(exception.getMessage()));
//		}
		return buildResponseEntityForSuccess(isExist);
	}

	/**
	 * Check Email ID Exist or Not
	 * 
	 * @param email
	 * @return true of the Email ID is already exist. Otherwise false
	 * 
	 */
	@GetMapping(value = "/email-is-exist")
	public ResponseEntity<APIResponse<Boolean>> emailIsExist(@RequestParam String email) {
		// TODO
		return null;
	}

	/**
	 * Check username Exist or Not
	 * 
	 * @param username
	 * @return true of the username is already exist. Otherwise false
	 */
	@GetMapping(value = "/username-is-exist")
	public ResponseEntity<APIResponse<Boolean>> usernameIseExist(@RequestParam String username) {
		// TODO
		return null;
	}

	@PostMapping(value = "/register")
	public ResponseEntity<APIResponse<Boolean>> register() {
		// TODO
		return null;
	}

	@PostMapping(value = "/generate-otp")
	public ResponseEntity<APIResponse<String>> generateOtpForToken(@RequestParam String mobileNumber) {
		// TODO
		return null;
	}

	@PostMapping(value = "/mob-login")
	public ResponseEntity<APIResponse<?>> loginWithMobile() {
		// TODO
		return null;
	}

	@PostMapping(value = "/email-login")
	public ResponseEntity<APIResponse<ResponseEntity<APIResponse<?>>>> loginWithEmail() {
		// TODO
		return null;
	}

	@PostMapping(value = "/login")
	public ResponseEntity<APIResponse<?>> loginWithUsername() {
		// TODO
		return null;
	}

	@PostMapping(value = "/validate-otp")
	public ResponseEntity<APIResponse<Boolean>> validateOtp(@RequestParam String txbId, @RequestParam String otp) {
		// TODO
		return null;
	}

	@PostMapping(value = "/otp-forgot-pwd")
	public ResponseEntity<APIResponse<String>> generateOtpForForgotPassword(@RequestParam String mobileNumber) {
		// TODO
		return null;
	}

	@PostMapping(value = "/reset-pwd")
	public ResponseEntity<APIResponse<?>> resetPassword(@RequestParam String username, @RequestParam String password) {
		// TODO
		return null;
	}

	@PostMapping(value = "/change-pwd")
	public ResponseEntity<APIResponse<?>> changePassword(@RequestParam String username,
			@RequestParam String oldPassword, @RequestParam String newPassword) {
		// TODO
		return null;
	}

	@PostMapping(value = "/logout")
	public ResponseEntity<APIResponse<Boolean>> logout() {
		// TODO
		return null;
	}

}
