package com.example.demo.service;

import com.example.demo.dao.GreetingDao;
import com.example.demo.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    private final GreetingDao greetingDao;

    @Autowired
    public GreetingService(GreetingDao greetingDao) {
        this.greetingDao = greetingDao;
    }

    public String greet(String name) {
        return String.format(greetingDao.findGreetingTemplate(), name);
    }

    public String farewell(String name) {
        return String.format(greetingDao.findFarewellTemplate(), name);
    }

    public String transform(String text) {
        return StringUtils.shout(StringUtils.reverse(text));
    }
}
