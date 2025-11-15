package com.p4h.solaitra.entite;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Staff {
  int id;
  String nom;
  String role;
  Departement departement;
}
