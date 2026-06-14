package com.snehal.controller;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.snehal.manager.Manager;
import com.snehal.dao.IssueProcessedDao;
import com.snehal.dao.IssueRawDao;
import com.snehal.dao.ManagerDao;
import com.snehal.dao.ProcessedMaterialDao;
import com.snehal.processedMaterial.IssueProcessed;
import com.snehal.processedMaterial.ProcessedMaterial;
import com.snehal.rawMaterial.IssueRaw;
import com.snehal.rawMaterial.RawMaterial;
import com.snehal.dao.RawMaterialDao;

@Controller
public class HomeController {
    String email;

    @Autowired
    RawMaterial rawmaterial;

    @Autowired
    RawMaterialDao rawmaterialdao;

    @Autowired
    ProcessedMaterial processedmaterial;

    @Autowired
    ProcessedMaterialDao processedmaterialdao;

    @Autowired
    Manager manager;

    @Autowired
    ManagerDao managerdao;
    
    @Autowired
    IssueRawDao issueRawDao;
    
    @Autowired
    IssueProcessedDao issueProcessedDao;

    @RequestMapping(path = "/login", method = RequestMethod.POST)
    public String search(Model model, HttpServletRequest request) {
        email = request.getParameter("email");
        String pass = request.getParameter("password");
        Manager manager = managerdao.getManager(email);
        System.out.println(manager);
        if (pass.equals(manager.getPassword())) {
            manager.setEmail(email);
            return "welcome";
        }
        else {
        return "index";
        }
    }
    @RequestMapping("/")
    public String index() {
        return "index";
    }
    @RequestMapping("welcome")
    public String welcome() {
        return "welcome";
    }

    @RequestMapping(path = "/submitMaterial", method = RequestMethod.POST)
    public String add(@ModelAttribute RawMaterial rawmaterial, HttpServletRequest request) {
        System.out.println(rawmaterial);
        int i = rawmaterialdao.insert(rawmaterial);
        return "welcome";
    }

    @RequestMapping(path = "/ChangePassword", method = RequestMethod.POST)
    public String changep(Model m, HttpServletRequest request) {
        manager = managerdao.getManager(email);
        String cpass = request.getParameter("currentPassword");
        String npass = request.getParameter("confirmPassword");
        if (cpass.equals(manager.getPassword())) {
            manager.setPassword(npass);
            managerdao.updateManager(manager);
            return "welcome";
        }
        return "error";
    }

    @RequestMapping(path = "/submitPMaterial", method = RequestMethod.POST)
    public String add1(@ModelAttribute ProcessedMaterial processedmaterial, HttpServletRequest request) {
        System.out.println(processedmaterial);
        int i = processedmaterialdao.insert(processedmaterial);
        return "welcome";
    }

    @RequestMapping(path = "/updateQuantity", method = RequestMethod.POST)
    public String deposit(Model model, HttpServletRequest request) {
        int id = Integer.parseInt(request.getParameter("id"));
        RawMaterial rawmaterial = rawmaterialdao.getMaterial(id);
        rawmaterial.setQuantity(Float.parseFloat(request.getParameter("quantity")));
        rawmaterialdao.updateRawmaterial(rawmaterial);
        return "welcome";
    }

    @RequestMapping(path = "/updatePQuantity", method = RequestMethod.POST)
    public String deposit1(Model model, HttpServletRequest request) {
        int id = Integer.parseInt(request.getParameter("id"));
        ProcessedMaterial processedmaterial = processedmaterialdao.getMaterial(id);
        processedmaterial.setQuantity(Float.parseFloat(request.getParameter("quantity")));
        processedmaterialdao.updateProcessedMaterial(processedmaterial);
        return "welcome";
    }
    @RequestMapping("AddMaterial")
    public String addMaterial() {
        return "AddMaterial";
    }

    @RequestMapping("ViewAll")
    public String viewall(Model model) {
        List<RawMaterial> rawmaterial = rawmaterialdao.getAllMaterials();
        model.addAttribute("rawlist", rawmaterial);
        return "ViewAll";
    }

    @RequestMapping("ViewAllPro")
    public String viewall1(Model model) {
        List<ProcessedMaterial> processedmaterial = processedmaterialdao.getAllMaterials();
        model.addAttribute("prolist", processedmaterial);
        return "ViewAllPro";
    }

    @RequestMapping(path = "/deleteMaterial", method = RequestMethod.POST)
    public String delete(Model model, HttpServletRequest request) {
        int id = Integer.parseInt(request.getParameter("id"));
        rawmaterialdao.deleteRaw(id);
        return "welcome";
    }

    @RequestMapping(path = "/deleteP", method = RequestMethod.POST)
    public String delete1(Model model, HttpServletRequest request) {
        int id = Integer.parseInt(request.getParameter("id"));
        processedmaterialdao.deleteRaw(id);
        return "welcome";
    }

    @RequestMapping("DeleteRaw")
    public String deleteRaw() {
        return "DeleteRaw";
    }

    @RequestMapping("UpdateRaw")
    public String updateRaw() {
        return "UpdateRaw";
    }

    @RequestMapping("AddItem")
    public String addItem() {
        return "AddProcessedMaterial";
    }

    @RequestMapping("ViewItem")
    public String viewItem() {
        return "ViewItem";
    }

    @RequestMapping("DeleteItem")
    public String deleteItem() {
        return "DeleteItem";
    }

    @RequestMapping("UpdateItem")
    public String updateItem() {
        return "UpdateItem";
    }

    @RequestMapping("IssueRaw")
    public String issueRaw() {
        return "IssueRaw";
    }
    @Transactional
    @RequestMapping(path = "IssuedRaw", method = RequestMethod.POST)
    public String issueRawMaterial(@ModelAttribute  IssueRaw issueraw, HttpServletRequest request) {
    	issueRawDao.save(issueraw);
    	RawMaterial rawMaterial = rawmaterialdao.getMaterial(issueraw.getRawId());
    	float newquantity = rawMaterial.getQuantity() - issueraw.getQuantity();
    	rawMaterial.setQuantity(newquantity);
    	
        return "welcome"; 
    }

    @RequestMapping("IssuePro")
    public String issuePro() {
        return "IssuePro";
    }
    @Transactional
    @RequestMapping(path = "IssuedPro", method = RequestMethod.POST)
    public String issueProMaterial(@ModelAttribute  IssueProcessed issuepro, HttpServletRequest request) {
    	issueProcessedDao.save(issuepro);
    	ProcessedMaterial processedMaterial = processedmaterialdao.getMaterial( issuepro.getProcessedId());
    	float newquantity = processedMaterial.getQuantity() - issuepro.getQuantity();
    	processedMaterial.setQuantity(newquantity);
    	
        return "welcome"; 
    }

    @RequestMapping("viewIssueRaw")
    public String issueView(Model model) {
        List<IssueRaw> issuedraw = issueRawDao.getAll();
        model.addAttribute("rawlist", issuedraw);
        return "ViewIssueRawLog";
    }

    
    @RequestMapping("viewIssuePro")
    public String issueItem(Model model) {
        List<IssueProcessed> issueProcessed = issueProcessedDao.getAll();
        model.addAttribute("prolist", issueProcessed);
        return "ViewIssueProLog";
    }


    @RequestMapping("UnavailRaw")
    public String unavailRaw(Model model) {
    	List<RawMaterial> allRawMaterials = rawmaterialdao.getAllMaterials();
        List<RawMaterial> unavailableRawMaterials = new ArrayList();
        for (RawMaterial material : allRawMaterials) {
            if (material.getQuantity() <= 0) {
                unavailableRawMaterials.add(material);
            }
        }
        model.addAttribute("rawlist", unavailableRawMaterials);
        return "UnavailRaw";
    }

    @RequestMapping("UnavailItem")
    public String unavailItem(Model model) {
    	List<ProcessedMaterial> allProMaterials = processedmaterialdao.getAllMaterials();
        List<ProcessedMaterial> unavailableProMaterials = new ArrayList();
        for (ProcessedMaterial material : allProMaterials) {
            if (material.getQuantity() <= 0) {
            	unavailableProMaterials.add(material);
            }
        }
        model.addAttribute("prolist", unavailableProMaterials);
        return "UnavailItem";
    }

    @RequestMapping("ChangePass")
    public String changePass() {
        return "ChangePass";
    }
}
