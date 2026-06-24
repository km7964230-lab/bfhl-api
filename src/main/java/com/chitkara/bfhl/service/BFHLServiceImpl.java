package com.chitkara.bfhl.service;

import com.chitkara.bfhl.dto.BFHLRequest;
import com.chitkara.bfhl.dto.BFHLResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BFHLServiceImpl implements BFHLService {


@Override
public BFHLResponse processData(BFHLRequest request) {

    if (request == null || request.getData() == null) {
        throw new IllegalArgumentException("Data array cannot be null");
    }

    List<String> oddNumbers = new ArrayList<>();
    List<String> evenNumbers = new ArrayList<>();
    List<String> alphabets = new ArrayList<>();
    List<String> specialCharacters = new ArrayList<>();

    long sum = 0;

    StringBuilder letters = new StringBuilder();

    for (String item : request.getData()) {

        if (item.matches("\\d+")) {

            long number = Long.parseLong(item);

            sum += number;

            if (number % 2 == 0) {
                evenNumbers.add(item);
            } else {
                oddNumbers.add(item);
            }

        } else if (item.matches("[a-zA-Z]+")) {

            alphabets.add(item.toUpperCase());

            for (char c : item.toCharArray()) {
                letters.append(c);
            }

        } else {

            specialCharacters.add(item);
        }
    }

    String concatString =
            createAlternatingCaps(
                    letters.reverse().toString()
            );

    return BFHLResponse.builder()
            .is_success(true)
            .user_id("khushi_rani_01072006")
            .email("km7964230@gmail.com")
            .roll_number("2310990548")
            .odd_numbers(oddNumbers)
            .even_numbers(evenNumbers)
            .alphabets(alphabets)
            .special_characters(specialCharacters)
            .sum(String.valueOf(sum))
            .concat_string(concatString)
            .build();
}

private String createAlternatingCaps(String str) {

    StringBuilder result = new StringBuilder();

    for (int i = 0; i < str.length(); i++) {

        if (i % 2 == 0) {
            result.append(
                    Character.toUpperCase(str.charAt(i))
            );
        } else {
            result.append(
                    Character.toLowerCase(str.charAt(i))
            );
        }
    }

    return result.toString();
}


}
