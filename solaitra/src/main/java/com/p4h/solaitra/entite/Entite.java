package com.p4h.solaitra.entite;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Entite {
  int id;
  String nom, email, photo, banniere, presentation;
  Categorie categorie;
  String[] images;
  Lien[] liens;
  Lieu[] lieux;
  Staff[] staffs;
  String[] abonnes;
}
