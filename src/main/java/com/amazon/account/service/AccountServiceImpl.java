package com.amazon.account.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.amazon.account.dto.AccountRequestDto;
import com.amazon.account.dto.AccountResponseDto;
import com.amazon.account.entity.AccountEntity;
import com.amazon.account.exception.ResourceNotFoundException;
import com.amazon.account.repository.AccountRepository;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository repository;

    public AccountServiceImpl(AccountRepository repository) {
        this.repository = repository;
    }

    // CREATE
    @Override
    public AccountResponseDto createAccount(AccountRequestDto request) {

        AccountEntity account = new AccountEntity();
        account.setName(request.getName());
        account.setEmail(request.getEmail());
        account.setPhone(request.getPhone());

        AccountEntity saved = repository.save(account);

        return mapToResponse(saved);
    }

    // GET BY ID
    @Override
    public AccountResponseDto getAccountById(Long id) {

        AccountEntity account = repository.findById(id.intValue())
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));

        return mapToResponse(account);
    }

    // GET ALL
    @Override
    public List<AccountResponseDto> getAllAccounts() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // UPDATE
    @Override
    public AccountResponseDto updateAccount(Long id, AccountRequestDto request) {

        AccountEntity account = repository.findById(id.intValue())
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));

        account.setName(request.getName());
        account.setEmail(request.getEmail());
        account.setPhone(request.getPhone());

        AccountEntity updated = repository.save(account);

        return mapToResponse(updated);
    }

    // DELETE
    @Override
    public void deleteAccount(Long id) {

        AccountEntity account = repository.findById(id.intValue())
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));

        repository.delete(account);
    }

    // MAPPING METHOD
    private AccountResponseDto mapToResponse(AccountEntity account) {

        AccountResponseDto dto = new AccountResponseDto();
        dto.setId(account.getId());
        dto.setName(account.getName());
        dto.setEmail(account.getEmail());
        dto.setPhone(account.getPhone());

        return dto;
    }
}
