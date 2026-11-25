package com.marcos.fintech_productservice.mapper;

import com.marcos.fintech_productservice.domain.model.Account;
import com.marcos.fintech_productservice.dto.AccountCreateDTO;
import com.marcos.fintech_productservice.dto.AccountResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    AccountResponseDTO toDto(Account account);

    @Mapping(target = "balance", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "creationDate", ignore = true)
    @Mapping(target = "id", ignore = true)
    Account toEntity(AccountCreateDTO dto);
}
