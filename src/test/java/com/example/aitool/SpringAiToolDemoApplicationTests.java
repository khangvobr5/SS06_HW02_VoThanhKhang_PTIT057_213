package com.example.aitool;

import com.example.aitool.model.TransferRequest;
import com.example.aitool.model.TransferResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class SpringAiToolDemoApplicationTests {

    @Autowired
    private ApplicationContext applicationContext;

    @Test
    void contextLoadsAndBeanIsRegistered() {
        // Kiểm tra bean bankTransferTool có trong context không
        boolean hasBean = applicationContext.containsBean("bankTransferTool");
        System.out.println(">>> CHECK BEAN 'bankTransferTool' REGISTERED: " + hasBean);
        assertNotNull(applicationContext.getBean("bankTransferTool"), "Bean bankTransferTool should be registered!");
        
        // Lấy bean ra và test thử
        @SuppressWarnings("unchecked")
        Function<TransferRequest, TransferResponse> bankTransferTool = 
            (Function<TransferRequest, TransferResponse>) applicationContext.getBean("bankTransferTool");
        
        TransferRequest request = new TransferRequest("12345", "67890", 5000.0);
        TransferResponse response = bankTransferTool.apply(request);
        
        System.out.println(">>> RESPONSE FROM TOOL: " + response);
        assertEquals("SUCCESS", response.status());
    }
}
