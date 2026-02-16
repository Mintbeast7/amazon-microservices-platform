package com.amazon.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.amazon.account.entity.AccountEntity;

public interface AccountRepository extends JpaRepository<AccountEntity, Integer> {
}
