package com.rashmita.bankservice.mapper;

import com.rashmita.common.constants.StatusConstants;
import com.rashmita.bankservice.entity.BankUser;
import com.rashmita.common.exception.NotFoundException;
import com.rashmita.bankservice.repository.BankUserRepository;
import com.rashmita.bankservice.security.entities.Role;
import com.rashmita.bankservice.security.entities.RoleEnum;
import com.rashmita.bankservice.security.entities.User;
import com.rashmita.bankservice.security.repositories.RoleRepository;
import com.rashmita.bankservice.security.repositories.UserRepository;
import com.rashmita.common.model.BankUserIdRequest;
import com.rashmita.common.model.BankUserRequest;
import com.rashmita.common.model.BankUserResponse;
import com.rashmita.common.model.BankUserUpdateRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class BankUserMapper {
    /**
     * rashmita subedi
     */
    @Autowired
    private final ModelMapper modelMapper;
    private final BankUserRepository bankUserRepository;
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public BankUser saveBankUserDetails(BankUserRequest bankUserRequestRequest) {
        String userRole = bankUserRequestRequest.getRole().toUpperCase();

// 1️⃣ Check if the role exists in DB, else create it
        Role role = roleRepository.findByName(RoleEnum.valueOf(userRole))
                .orElseGet(() -> {
                    Role newRole = new Role();
                    newRole.setName(RoleEnum.valueOf(userRole));
                    newRole.setDescription(RoleEnum.valueOf(userRole).name());
                    return roleRepository.save(newRole);
                });

        BankUser bankUser = new BankUser();
        bankUser.setCode(UUID.randomUUID().toString());
        bankUser.setPassword(passwordEncoder.encode(bankUserRequestRequest.getPassword()));
        bankUser.setEmail(bankUserRequestRequest.getEmail());
        bankUser.setMobile(bankUserRequestRequest.getMobile());
        bankUser.setFirstName(bankUserRequestRequest.getFirstName());
        bankUser.setLastName(bankUserRequestRequest.getLastName());
        bankUser.setGender(bankUserRequestRequest.getGender());
        bankUser.setStatus(StatusConstants.CREATED);
        bankUser.setRole(role);

        User user = new User();
        user.setEmail(bankUserRequestRequest.getEmail());
        user.setPassword(passwordEncoder.encode(bankUserRequestRequest.getPassword()));
        user.setRole(role);
        user.setStatus(StatusConstants.CREATED);
        user.setFullName(bankUserRequestRequest.getFirstName() + " " + bankUserRequestRequest.getLastName());
        userRepository.save(user);
        return bankUserRepository.save(bankUser);
    }

    public BankUser updateBankUser(BankUserUpdateRequest bankUserUpdateRequest) {

        String email = bankUserUpdateRequest.getEmail();
        BankUser bankUser = bankUserRepository.getByEmail(email);
        if (bankUserUpdateRequest.getEmail() != null) {
            bankUser.setMobile(bankUserUpdateRequest.getMobile());
            bankUser.setFirstName(bankUserUpdateRequest.getFirstName());
            bankUser.setLastName(bankUserUpdateRequest.getLastName());
            bankUser.setGender(bankUserUpdateRequest.getGender());
            bankUser.setStatus(StatusConstants.UPDATED);
        }
        return bankUserRepository.save(bankUser);
    }

    public BankUserResponse getDetailsById(BankUserIdRequest bankUserIdRequest) throws NotFoundException {

        BankUser bankUser = bankUserRepository.getBankUserDetailsById(bankUserIdRequest)
                .orElseThrow(() -> new NotFoundException("BankUser not found"));

        if (bankUser.getStatus() == StatusConstants.DELETED || bankUser.getEmail() == null) {
            throw new NotFoundException("BankUser is inactive or email");
        }

        return modelMapper.map(bankUser, BankUserResponse.class);
    }

//    public BankResponse getByEmail(BankNameRequest bankNameRequest) throws NotFoundException {
//        Bank bank = bankRepository.getBankDetailsByBankNameIgnoreCase(String.valueOf(bankNameRequest))
//                .orElseThrow(() -> new NotFoundException("Bank not found"));
//
//        if (bank.getStatus() == StatusConstants.DELETED || bank.getBankCode() == null) {
//            throw new NotFoundException("Bank is inactive or missing bank code");
//        }
//        return modelMapper.map(bank, BankResponse.class);
//    }

    public void deleteBankUser(BankUserIdRequest bankUserIdRequest) {
        Optional<BankUser> bankUserOptional = bankUserRepository.findById(bankUserIdRequest.getBankUserId());

        if (bankUserOptional.isPresent()) {
            BankUser foundBankUser = bankUserOptional.get();
            foundBankUser.setStatus(StatusConstants.DELETED);
            bankUserRepository.save(foundBankUser);
        } else {
            System.out.println("Bank User does not exist");
        }
    }

    public void blockBankUser(BankUserIdRequest bankUserIdRequest) {
        Optional<BankUser> bankUserOptional = bankUserRepository.findById(bankUserIdRequest.getBankUserId());
        if (bankUserOptional.isPresent()) {
            if (bankUserOptional.get().getStatus() != StatusConstants.DELETED) {
                BankUser foundBankUser = bankUserOptional.get();
                foundBankUser.setStatus(StatusConstants.BLOCKED);
            }
        } else {
            System.out.println("Bank User does not exist");
        }
    }

    public void unblockBankUser(BankUserIdRequest bankUserIdRequest) {
        Optional<BankUser> bankUserOptional = bankUserRepository.findById(bankUserIdRequest.getBankUserId());
        if (bankUserOptional.isPresent()) {
            if (bankUserOptional.get().getStatus() == StatusConstants.BLOCKED) {
                BankUser foundbankUser = bankUserOptional.get();
                foundbankUser.setStatus(StatusConstants.UNBLOCKED);
            }
        } else {
            System.out.println("Only blocked Bank User can be unblocked");
        }
    }
}
