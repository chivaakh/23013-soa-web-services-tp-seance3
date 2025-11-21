package com.supnum.soapbibliotheque.endpoint;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.supnum.livre.AddLivreRequest;
import com.supnum.livre.AddLivreResponse;
import com.supnum.livre.DeleteLivreRequest;
import com.supnum.livre.DeleteLivreResponse;
import com.supnum.livre.GetAllLivresRequest;
import com.supnum.livre.GetAllLivresResponse;
import com.supnum.livre.GetLivreRequest;
import com.supnum.livre.GetLivreResponse;
import com.supnum.livre.Livre;
import com.supnum.soapbibliotheque.service.BibliothequeService;

@Endpoint
public class BibliothequeEndpoint {
    private static final String NAMESPACE_URI = "http://supnum.com/livre";
    
    @Autowired
    private BibliothequeService bibliothequeService;
    
    // Récupérer un livre par ISBN
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetLivreRequest")
    @ResponsePayload
    public GetLivreResponse getLivre(@RequestPayload GetLivreRequest request) {
        GetLivreResponse response = new GetLivreResponse();
        Livre livre = bibliothequeService.getLivreByIsbn(request.getIsbn());
        response.setLivre(livre);
        return response;
    }
    
    // Récupérer tous les livres
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetAllLivresRequest")
    @ResponsePayload
    public GetAllLivresResponse getAllLivres(@RequestPayload GetAllLivresRequest request) {
        GetAllLivresResponse response = new GetAllLivresResponse();
        response.getLivre().addAll(bibliothequeService.getAllLivres());
        return response;
    }
    
    // Ajouter un nouveau livre
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "AddLivreRequest")
    @ResponsePayload
    public AddLivreResponse addLivre(@RequestPayload AddLivreRequest request) {
        AddLivreResponse response = new AddLivreResponse();
        Livre livre = bibliothequeService.addLivre(request.getLivre());
        response.setLivre(livre);
        return response;
    }
    
    // Supprimer un livre
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "DeleteLivreRequest")
    @ResponsePayload
    public DeleteLivreResponse deleteLivre(@RequestPayload DeleteLivreRequest request) {
        DeleteLivreResponse response = new DeleteLivreResponse();
        boolean success = bibliothequeService.deleteLivre(request.getIsbn());
        response.setSuccess(success);
        return response;
    }
}