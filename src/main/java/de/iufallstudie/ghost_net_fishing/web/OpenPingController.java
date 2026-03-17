package de.iufallstudie.ghost_net_fishing.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class OpenPingController {

    @GetMapping("/nets/open-ping")
    @ResponseBody
    public String openPing() {
        return "open-ok";
    }
}
