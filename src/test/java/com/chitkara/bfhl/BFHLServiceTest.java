package com.chitkara.bfhl;

import com.chitkara.bfhl.dto.BFHLRequest;
import com.chitkara.bfhl.dto.BFHLResponse;
import com.chitkara.bfhl.service.BFHLService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BFHLServiceTest {


@Autowired
private BFHLService bfhlService;

@Test
void shouldProcessInputCorrectly() {

    BFHLRequest request = new BFHLRequest();

    request.setData(
            Arrays.asList(
                    "2",
                    "a",
                    "y",
                    "4",
                    "&",
                    "-",
                    "*",
                    "5",
                    "92",
                    "b"
            )
    );

    BFHLResponse response =
            bfhlService.processData(request);

    assertNotNull(response);

    assertEquals("103", response.getSum());

    assertEquals(
            Arrays.asList("5"),
            response.getOdd_numbers()
    );

    assertEquals(
            Arrays.asList("2", "4", "92"),
            response.getEven_numbers()
    );

    assertEquals(
            Arrays.asList("A", "Y", "B"),
            response.getAlphabets()
    );

    assertEquals(
            Arrays.asList("&", "-", "*"),
            response.getSpecial_characters()
    );

    assertEquals(
            "ByA",
            response.getConcat_string()
    );
}

@Test
void shouldThrowExceptionWhenDataIsNull() {

    BFHLRequest request = new BFHLRequest();

    request.setData(null);

    assertThrows(
            IllegalArgumentException.class,
            () -> bfhlService.processData(request)
    );
}


}
