package com.chitkara.bfhl.service;

import com.chitkara.bfhl.dto.BFHLRequest;
import com.chitkara.bfhl.dto.BFHLResponse;

public interface BFHLService {

    BFHLResponse processData(BFHLRequest request);

}