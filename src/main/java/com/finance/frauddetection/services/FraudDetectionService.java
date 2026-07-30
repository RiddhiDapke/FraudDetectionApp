package com.finance.frauddetection.services;

import com.finance.frauddetection.model.Customer;
import com.finance.frauddetection.model.Transaction;
import com.finance.frauddetection.repository.CustomerRepository;
import com.finance.frauddetection.repository.ITransactionRepository;
//import com.finance.frauddetection.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class FraudDetectionService {
    private ITransactionRepository transactionRepository;
    private CustomerRepository customerRepository;
    public FraudDetectionService(ITransactionRepository transactionRepository, CustomerRepository customerRepository){
        this.transactionRepository = transactionRepository;
        this.customerRepository = customerRepository;

    }

    public List<Transaction> getAllTransaction(){
        return transactionRepository.findAll();

    }

    public Transaction getTransactionById(int id){
        return transactionRepository.findById(id);
    }

    public Transaction processTransaction(Transaction transaction){
        int newGenerationIdTxn =  transactionRepository.save(transaction);
        transaction.setId(newGenerationIdTxn);

        List<String> reasons = new ArrayList<>();

        //fraud detection
        //rule 1 =high amount
        int riskScore =0;
        if(transaction.getAmount().compareTo(new BigDecimal(10000))>0){
            reasons.add("High transactions of amount Rs.( "+ transaction.getAmount() +")");
            riskScore += 40;
        }
        //rile=odd hours//
        int hour =  transaction.getTxnTimestamp().getHour();
        if(hour>0 && hour<5){
            reasons.add("Transaction made during odd hours ( "+ hour +":00)");
            riskScore +=20;
        }

        // location mismatch

        Customer customer = customerRepository.getCustomerById(transaction.getCustomerId());

        if(customer!=null && !customer.getRegisteredCountry().equalsIgnoreCase(transaction.getTxnCountry())){
            reasons.add("Customer country mismatched" + transaction.getTxnCountry());
            riskScore+=30;
        }

        if(!reasons.isEmpty()){
//            transactionRepository.updateTransactionToFlagged(transaction);
            transactionRepository.updateStatus(transaction.getId(), "FLAGGED");
        }else{
//            transactionRepository.updateTransactionToSuccess(transaction);
            transactionRepository.updateStatus(transaction.getId(), "SUCCESS");
        }


       return transaction;
    }
}
