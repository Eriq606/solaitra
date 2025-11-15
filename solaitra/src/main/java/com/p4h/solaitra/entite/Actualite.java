package com.p4h.solaitra.entite;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Actualite {
  int id;
  String titre, texte;
  LocalDateTime dateheure;
  String[] images;
  Entite entite;
}
