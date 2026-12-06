package com.ecommerce.customer.service;

import com.ecommerce.cart.entity.Cart;
import com.ecommerce.cart.repository.CartRepository;
import com.ecommerce.customer.dto.CustomerRequestDTO;
import com.ecommerce.customer.dto.CustomerResponseDTO;
import com.ecommerce.customer.entity.Customer;
import com.ecommerce.customer.mapper.CustomerMapper;
import com.ecommerce.customer.repository.CustomerRepository;
import com.ecommerce.common.exception.ResourceNotFoundException;
import com.ecommerce.common.exception.DuplicateEmailException;
import com.ecommerce.common.exception.DuplicatePhoneException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CartRepository cartRepository;
    private final CustomerMapper customerMapper;


    @Transactional
    public CustomerResponseDTO addCustomer(CustomerRequestDTO requestDTO) {

        if (customerRepository.existsByEmail(requestDTO.getEmail())) {
            throw new DuplicateEmailException("Email already exists");
        }

        if (customerRepository.existsByPhone(requestDTO.getPhone())) {
            throw new DuplicatePhoneException("Phone already exists");
        }

        Customer customer = customerMapper.toCustomer(requestDTO);

        Customer savedCustomer = customerRepository.save(customer);
        Cart cart = new Cart();
        cart.setCustomer(savedCustomer);

        cartRepository.save(cart);

        return customerMapper.toResponse(savedCustomer);
    }


    @Transactional(readOnly = true)
    public List<CustomerResponseDTO> getAllCustomers() {

        List<Customer> customers = customerRepository.findAll();

        List<CustomerResponseDTO> response = new ArrayList<>();

        for (Customer customer : customers) {
            response.add(customerMapper.toResponse(customer));
        }

        return response;
    }


    @Transactional(readOnly = true)
    public CustomerResponseDTO getCustomerById(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found"));

        return customerMapper.toResponse(customer);
    }


    @Transactional
    public CustomerResponseDTO updateCustomer(
            Long id, CustomerRequestDTO requestDTO) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found"));

        Customer emailCustomer = customerRepository
                .findByEmail(requestDTO.getEmail()).orElse(null);

        if (emailCustomer != null && !emailCustomer.getId().equals(id)) {
            throw new DuplicateEmailException("Email already exists");
        }

        Customer phoneCustomer = customerRepository
                .findByPhone(requestDTO.getPhone()).orElse(null);

        if (phoneCustomer != null && !phoneCustomer.getId().equals(id)) {
            throw new DuplicatePhoneException("Phone already exists");
        }

        customer.setFirstName(requestDTO.getFirstName());
        customer.setLastName(requestDTO.getLastName());
        customer.setEmail(requestDTO.getEmail());
        customer.setPhone(requestDTO.getPhone());
        customer.setAddress(requestDTO.getAddress());

        Customer updatedCustomer = customerRepository.save(customer);

        return customerMapper.toResponse(updatedCustomer);
    }


    @Transactional
    public void deleteCustomer(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found"));

        customerRepository.delete(customer);
    }
}