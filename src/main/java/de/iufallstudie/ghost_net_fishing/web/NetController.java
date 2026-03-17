package de.iufallstudie.ghost_net_fishing.web;

import de.iufallstudie.ghost_net_fishing.domain.GhostNet;
import de.iufallstudie.ghost_net_fishing.domain.Person;
import de.iufallstudie.ghost_net_fishing.domain.Role;
import de.iufallstudie.ghost_net_fishing.domain.Status;
import de.iufallstudie.ghost_net_fishing.repo.GhostNetRepository;
import de.iufallstudie.ghost_net_fishing.repo.PersonRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/nets")
public class NetController {

    private final GhostNetRepository nets;
    private final PersonRepository persons;

    public NetController(GhostNetRepository nets, PersonRepository persons) {
        this.nets = nets;
        this.persons = persons;
    }


    // LISTE: offene Netze
    @GetMapping("/open")
    public String openNets(Model model) {
        model.addAttribute(
                "nets",
                nets.findByStatusIn(List.of(Status.REPORTED, Status.SCHEDULED))
        );
        return "nets-open";
    }

    // FORM: neues Netz melden
    @GetMapping("/new")
    public String newNetForm(Model model) {
        model.addAttribute("form", new ReportNetForm());
        return "nets-new";
    }

    // SUBMIT: neues Netz melden

    @PostMapping("/new")
    public String submitNewNet(
            @Valid @ModelAttribute("form") ReportNetForm form,
            BindingResult bindingResult
    ) {
        if (bindingResult.hasErrors()) {
            return "nets-new";
        }

        GhostNet net = new GhostNet(
                form.getLatitude(),
                form.getLongitude(),
                form.getEstimatedSize()
        );
        net.setStatus(Status.REPORTED);

        nets.save(net);
        return "redirect:/";
    }


    // DETAILSEITE
    @GetMapping("/{id}")
    public String netDetail(@PathVariable Long id, Model model) {
        GhostNet net = nets.findById(id).orElseThrow();

        model.addAttribute("net", net);
        model.addAttribute("takeForm", new TakeRescueForm());
        model.addAttribute("missingForm", new MarkMissingForm());

        return "nets-detail";
    }

    // BERGUNG ÜBERNEHMEN
    @PostMapping("/{id}/take")
    public String takeRescue(
            @PathVariable Long id,
            @Valid @ModelAttribute("takeForm") TakeRescueForm form,
            BindingResult bindingResult,
            Model model
    ) {
        GhostNet net = nets.findById(id).orElseThrow();

        if (bindingResult.hasErrors()) {
            model.addAttribute("net", net);
            model.addAttribute("missingForm", new MarkMissingForm());
            return "nets-detail";
        }

        Person rescuer = new Person();
        rescuer.setName(form.getName());
        rescuer.setPhone(form.getPhone());
        rescuer.setRole(Role.RESCUER);
        persons.save(rescuer);

        net.setRescuer(rescuer);
        net.setStatus(Status.SCHEDULED);
        nets.save(net);

        return "redirect:/nets/" + id;
    }


    // ALS GEBORGEN MARKIEREN 

    @PostMapping("/{id}/recovered")
    public String markRecovered(@PathVariable Long id) {
        GhostNet net = nets.findById(id).orElseThrow();

        net.setStatus(Status.RECOVERED);
        nets.save(net);

        return "redirect:/nets/" + id;
    }


    // ALS VERSCHOLLEN MELDEN

    @PostMapping("/{id}/missing")
    public String markMissing(
            @PathVariable Long id,
            @Valid @ModelAttribute("missingForm") MarkMissingForm form,
            BindingResult bindingResult,
            Model model
    ) {
        GhostNet net = nets.findById(id).orElseThrow();

        if (bindingResult.hasErrors()) {
            model.addAttribute("net", net);
            model.addAttribute("takeForm", new TakeRescueForm());
            return "nets-detail";
        }

        Person reporter = new Person();
        reporter.setName(form.getName());
        reporter.setPhone(form.getPhone());
        reporter.setRole(Role.REPORTER);
        persons.save(reporter);

        net.setStatus(Status.MISSING);
        nets.save(net);

        return "redirect:/nets/open";
    }
}
