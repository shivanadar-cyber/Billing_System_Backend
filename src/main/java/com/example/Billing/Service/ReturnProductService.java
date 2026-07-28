package com.example.Billing.Service;

import com.example.Billing.dto.ReturnRequestDTO;
import com.example.Billing.dto.ReturnResponseDTO;

import java.util.List;

public interface ReturnProductService {


    ReturnResponseDTO returnProduct(ReturnRequestDTO request);

    ReturnResponseDTO getReturnById(Long returnId);

    List<ReturnResponseDTO> getAllReturns();

    List<ReturnResponseDTO> getReturnsByDate(String date);

    List<ReturnResponseDTO> getReturnsBetweenDates(String startDate,
                                                   String endDate);

}
