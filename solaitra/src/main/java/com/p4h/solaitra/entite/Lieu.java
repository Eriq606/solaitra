package com.p4h.solaitra.entite;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Lieu {
  int id;
  String nom;
  double x, y;
}
