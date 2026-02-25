package com.dine_smart.ai.controller;

import com.dine_smart.ai.dao.DataInsertDao;
import com.dine_smart.ai.service.KnowledgeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/data")
public class DataController {

    private final KnowledgeService knowledgeService;

    public DataController(KnowledgeService knowledgeService) {
        this.knowledgeService = knowledgeService;
    }

    @GetMapping("/load")
    public String loadData(@RequestBody DataInsertDao DataInsertDao) {


        try {
            knowledgeService.addKnowledge(
                    DataInsertDao.getTitle(),
                    DataInsertDao.getCategory(),
                    DataInsertDao.getItemType(),
                    DataInsertDao.getPrice(),
                    DataInsertDao.getContent(),
                    DataInsertDao.getAvailable()
            );

            return "Sample restaurant data inserted successfully!";
        }catch (Exception e){

            return "Sorry for not responding ,we have facing server issue, Thanks";

        }




//        knowledgeService.addKnowledge(
//                "Masala Dosa",
//                "menu",
//                "veg",
//                80.0,
//                "Masala Dosa is a veg breakfast item costing 80 rupees"
//        );
//
//        knowledgeService.addKnowledge(
//                "Chicken Biryani",
//                "menu",
//                "non-veg",
//                250.0,
//                "Chicken Biryani is a spicy non-veg lunch item costing 250 rupees"
//        );
//
//        knowledgeService.addKnowledge(
//                "Opening Hours",
//                "info",
//                "general",
//                null,
//                "Restaurant is open from 7 AM to 10 PM"
//        );


    }
}

