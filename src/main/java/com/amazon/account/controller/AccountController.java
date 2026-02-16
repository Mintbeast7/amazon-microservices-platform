package com.amazon.account.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.amazon.account.dto.AccountRequestDto;
import com.amazon.account.dto.AccountResponseDto;
import com.amazon.account.service.AccountService;

@RestController
@RequestMapping("/accounts")
public class AccountController {

	private AccountService accountService;

	public AccountController(AccountService accountService) {
		this.accountService = accountService;
	}

	// CREATE
	@PostMapping
	public AccountResponseDto createAccount(@RequestBody AccountRequestDto request) {
		return accountService.createAccount(request);
	}

	// GET BY ID
	@GetMapping("/{id}")
	public AccountResponseDto getAccountById(@PathVariable Long id) {
		return accountService.getAccountById(id);
	}

	// GET ALL
	@GetMapping
	public List<AccountResponseDto> getAllAccounts() {
		return accountService.getAllAccounts();
	}

	// UPDATE
	@PutMapping("/{id}")
	public AccountResponseDto updateAccount(@PathVariable Long id, @RequestBody AccountRequestDto request) {
		return accountService.updateAccount(id, request);
	}

	// DELETE
	@DeleteMapping("/{id}")
	public String deleteAccount(@PathVariable Long id) {
		accountService.deleteAccount(id);
		return "Account deleted successfully";
	}
}
