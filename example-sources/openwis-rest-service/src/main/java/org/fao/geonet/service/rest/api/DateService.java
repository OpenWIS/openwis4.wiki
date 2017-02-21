package org.fao.geonet.service.rest.api;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.stereotype.Controller;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import java.util.Date;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import org.fao.geonet.api.API;

@RequestMapping(value = {
    "/api/date",
    "/api/" + API.VERSION_0_1 +
        "/date"
})
@Api(value = "date",
    tags = "date",
    description = "date operations")
@Controller("date")
public class DateService{
    
     @ApiOperation(
        value = "Get date",
        notes = "",
        nickname = "getDate")
    @RequestMapping(
        produces = MediaType.APPLICATION_JSON_VALUE,
        method = RequestMethod.GET)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public String getDate(){
        String dateString = new Date().toString();
        String jsonString = "{\"date\":\"" + dateString + "\"}";
        return jsonString;
    }

}