package com.example.aitool.config;

import com.example.aitool.model.TransferRequest;
import com.example.aitool.model.TransferResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

import java.util.UUID;
import java.util.function.Function;

@Configuration
public class BankTransferToolConfig {

    private static final double MOCK_BALANCE = 10000.0;

    @Bean
    @Description("Công cụ thực hiện chuyển khoản ngân hàng. Hàm này giả lập quá trình xử lý Core Banking để kiểm tra số dư và thực hiện chuyển tiền. (Tool for performing bank transfers between accounts)")
    public Function<TransferRequest, TransferResponse> bankTransferTool() {
        return request -> {
            System.out.println("Processing transfer request: " + request);

            if (request.amount() <= 0) {
                return new TransferResponse("FAILED", "Số tiền chuyển khoản phải lớn hơn 0", null);
            }

            if (MOCK_BALANCE >= request.amount()) {
                String transactionId = UUID.randomUUID().toString();
                System.out.println("Transfer successful. Transaction ID: " + transactionId);
                return new TransferResponse("SUCCESS", "Chuyển khoản thành công", transactionId);
            } else {
                System.out.println("Transfer failed. Insufficient balance.");
                return new TransferResponse("FAILED", "Tài khoản nguồn không đủ số dư", null);
            }
        };
    }
}
