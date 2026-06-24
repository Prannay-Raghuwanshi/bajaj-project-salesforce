package com.bfhl.service.impl;

import com.bfhl.config.BfhlProperties;
import com.bfhl.dto.BfhlRequest;
import com.bfhl.dto.BfhlResponse;
import com.bfhl.service.BfhlService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    private final BfhlProperties properties;

    public BfhlServiceImpl(BfhlProperties properties) {
        this.properties = properties;
    }

    @Override
    public BfhlResponse processRequest(BfhlRequest request) {
        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        List<Character> allLetters = new ArrayList<>();
        long sum = 0;

        for (String item : request.getData()) {
            if (isNumeric(item)) {
                long value = Long.parseLong(item);
                sum += value;
                if (value % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }
            } else if (isAlphabetic(item)) {
                alphabets.add(item.toUpperCase());
                for (char c : item.toCharArray()) {
                    if (Character.isLetter(c)) {
                        allLetters.add(c);
                    }
                }
            } else {
                specialCharacters.add(item);
                for (char c : item.toCharArray()) {
                    if (Character.isLetter(c)) {
                        allLetters.add(c);
                    }
                }
            }
        }

        return new BfhlResponse(
                true,
                properties.buildUserId(),
                properties.getEmail(),
                properties.getRollNumber(),
                oddNumbers,
                evenNumbers,
                alphabets,
                specialCharacters,
                String.valueOf(sum),
                buildConcatString(allLetters)
        );
    }

    private boolean isNumeric(String value) {
        if (value == null || value.isEmpty()) {
            return false;
        }
        return value.matches("-?\\d+");
    }

    private boolean isAlphabetic(String value) {
        if (value == null || value.isEmpty()) {
            return false;
        }
        return value.chars().allMatch(Character::isLetter);
    }

    private String buildConcatString(List<Character> letters) {
        if (letters.isEmpty()) {
            return "";
        }

        List<Character> reversed = new ArrayList<>(letters);
        Collections.reverse(reversed);

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < reversed.size(); i++) {
            char c = reversed.get(i);
            if (i % 2 == 0) {
                result.append(Character.toUpperCase(c));
            } else {
                result.append(Character.toLowerCase(c));
            }
        }
        return result.toString();
    }
}
