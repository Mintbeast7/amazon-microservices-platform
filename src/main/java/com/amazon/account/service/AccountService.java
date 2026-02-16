package com.amazon.account.service;

import java.util.List;
import com.amazon.account.dto.AccountRequestDto;
import com.amazon.account.dto.AccountResponseDto;

public interface AccountService {

	AccountResponseDto createAccount(AccountRequestDto request);

	AccountResponseDto getAccountById(Long id);

	List<AccountResponseDto> getAllAccounts();

	AccountResponseDto updateAccount(Long id, AccountRequestDto request);

	void deleteAccount(Long id);
}
