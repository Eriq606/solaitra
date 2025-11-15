package com.p4h.solaitra.entite;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Evenement {
  int id;
  String nom, description;
  LocalDateTime debut, fin;
  String[] images;
  Entite entite;
  Lieu lieu;
  Categorie categorie;
}
