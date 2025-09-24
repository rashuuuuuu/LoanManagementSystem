package com.rashmita.bankservice.mapper;
import com.rashmita.common.constants.StatusConstants;
import com.rashmita.bankservice.entity.Bank;
import com.rashmita.bankservice.entity.BankAdmin;
import com.rashmita.common.exception.NotFoundException;
import com.rashmita.bankservice.repository.BankAdminRepository;
import com.rashmita.bankservice.repository.BankRepository;
import com.rashmita.bankservice.security.entities.Role;
import com.rashmita.bankservice.security.entities.RoleEnum;
import com.rashmita.bankservice.security.entities.User;
import com.rashmita.bankservice.security.repositories.RoleRepository;
import com.rashmita.bankservice.security.repositories.UserRepository;
import com.rashmita.common.model.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class BankMapper {
    private final BankRepository bankRepository;
    /**
     * rashmita subedi
     */
    @Autowired
    private final ModelMapper modelMapper;
    private final BankAdminRepository bankAdminRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    @Transactional
    public Bank saveBankDetails(BankRequest bankRequest) {
        Role bankAdminRole = roleRepository.findByName(RoleEnum.BANKADMIN)
                .orElseThrow(() -> new RuntimeException("Role BANK_ADMIN not found"));
        // 1. Create and save bank first
        Bank bank = new Bank();
        bank.setBankName(bankRequest.getBankName());
        bank.setBankAddress(bankRequest.getBankAddress());
        bank.setBankCode(bankRequest.getBankCode());
        bank.setCode(UUID.randomUUID().toString());
        bank.setEstablishedDate(bankRequest.getEstablishedDate());
        bank.setStatus(StatusConstants.CREATED);
        bank = bankRepository.save(bank);
        // create and save user
        User user =new User();
        user.setFullName(bankRequest.getBankAdminRequest().getAdminName());
        user.setEmail(bankRequest.getBankAdminRequest().getEmail());
        user.setPassword(passwordEncoder.encode(bankRequest.getBankAdminRequest().getPassword()));
        user.setRole(bankAdminRole);
        user.setStatus(StatusConstants.CREATED);
        userRepository.save(user);

        // 2. Create and save bank admin
        BankAdmin bankAdmin = new BankAdmin();
        bankAdmin.setAdminName(bankRequest.getBankAdminRequest().getAdminName());
        bankAdmin.setStatus(StatusConstants.CREATED);
        bankAdmin.setEmail(bankRequest.getBankAdminRequest().getEmail());
        bankAdmin.setMobile(bankRequest.getBankAdminRequest().getMobile());
        bankAdmin.setPassword(passwordEncoder.encode(bankRequest.getBankAdminRequest().getPassword()));
        bankAdmin.setGender(bankRequest.getBankAdminRequest().getGender());
        bankAdmin.setBank(bank);
        bankAdmin = bankAdminRepository.save(bankAdmin);
        // 3. Link back (if bidirectional)
        bank.setBankAdmin(bankAdmin);
        return bank;
    }

    public Bank updateBankDetails(BankUpdateRequest bankUpdateRequest) {

        String bankCode = bankUpdateRequest.getBankCode();
        Bank bank = bankRepository.getByBankCode(bankCode);
        if (bankUpdateRequest.getBankName() != null) {
            bank.setBankName(bankUpdateRequest.getBankName());
            bank.setBankAddress(bankUpdateRequest.getBankAddress());
            bank.setEstablishedDate(bankUpdateRequest.getEstablishedDate());
        }
        return bankRepository.save(bank);
    }

    public BankResponse getDetailsById(BankIdRequest bankIdRequest) throws NotFoundException {

        Bank bank = bankRepository.getBankDetailsById(bankIdRequest)
                .orElseThrow(() -> new NotFoundException("Bank not found"));

        if (bank.getStatus() == StatusConstants.DELETED || bank.getBankCode() == null) {
            throw new NotFoundException("Bank is inactive or missing bank code");
        }

        return modelMapper.map(bank, BankResponse.class);
    }

    public BankResponse getByBankName(BankNameRequest bankNameRequest) throws NotFoundException {
        Bank bank = bankRepository.getBankDetailsByBankNameIgnoreCase(String.valueOf(bankNameRequest))
                .orElseThrow(() -> new NotFoundException("Bank not found"));

        if (bank.getStatus() == StatusConstants.DELETED || bank.getBankCode() == null) {
            throw new NotFoundException("Bank is inactive or missing bank code");
        }
        return modelMapper.map(bank, BankResponse.class);
    }

    public void deleteBank(BankIdRequest bankIdRequest) {
        Optional<Bank> bankOptional = bankRepository.findById(bankIdRequest);

        if (bankOptional.isPresent()) {
            Bank foundBank = bankOptional.get();
            foundBank.setStatus(StatusConstants.DELETED);
            bankRepository.save(foundBank);
        } else {
            System.out.println("Bank does not exist");
        }
    }

}