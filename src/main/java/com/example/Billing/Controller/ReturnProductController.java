package com.example.Billing.Controller;

import com.example.Billing.dto.ReturnRequestDTO;
import com.example.Billing.dto.ReturnResponseDTO;
import com.example.Billing.Service.ReturnProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff/returns")
@RequiredArgsConstructor
public class ReturnProductController {

    private final ReturnProductService returnProductService;

    // Return Product
    @PostMapping
    public ReturnResponseDTO returnProduct(@RequestBody ReturnRequestDTO request) {
        return returnProductService.returnProduct(request);
    }

    // Get Return by ID
    @GetMapping("/{id}")
    public ReturnResponseDTO getReturnById(@PathVariable Long id) {
        return returnProductService.getReturnById(id);
    }

    // Get All Returns
    @GetMapping
    public List<ReturnResponseDTO> getAllReturns() {
        return returnProductService.getAllReturns();
    }

    // Search Returns by Date
    @GetMapping("/date/{date}")
    public List<ReturnResponseDTO> getReturnsByDate(@PathVariable String date) {
        return returnProductService.getReturnsByDate(date);
    }

    // Search Returns Between Dates
    @GetMapping("/between")
    public List<ReturnResponseDTO> getReturnsBetweenDates(
            @RequestParam String startDate,
            @RequestParam String endDate) {

        return returnProductService.getReturnsBetweenDates(startDate, endDate);
    }
}
