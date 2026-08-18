package br.pucpr.planet;

import br.pucpr.user.Theme;
import java.util.ArrayList;
import java.util.Locale;

public class PlanetasPrinter {
  public void print(ArrayList<Planet> planets, boolean alignRight, Theme theme) {
    if (planets == null || planets.isEmpty()) {
      System.out.println("lista de planetas vazia");
      return;
    }

    final var borderChar = theme.getBorderChar();
    final var borderWidth = 88;
    var sb = new StringBuilder();

    sb.repeat(borderChar, borderWidth).append("\n");
    sb.append(
        String.format(
            "| %-15s | %15s | %18s | %17s | %-7s |%n",
            "NOME", "DIÂMETRO", "DIST. SOL (KM)", "DIST. SOL (UA)", "TIPO"));
    sb.repeat(borderChar, borderWidth).append("\n");

    for (var planet : planets) {
      if (planet == null) {
        continue;
      }

      sb.append(
          String.format(
              Locale.forLanguageTag("pt-BR"),
              "| %-15s | %15s | %18s | %17s | %-7s |%n",
              planet.name(),
              String.format(Locale.forLanguageTag("pt-BR"), "%,.1f", planet.diameterKm()),
              String.format(Locale.forLanguageTag("pt-BR"), "%,d", planet.sunDistanceKm()),
              String.format(
                  Locale.forLanguageTag("pt-BR"), "%,.2f", planet.sunDistanceKm() / 149_600_000.0),
              formatType(planet.type())));
    }

    sb.repeat(borderChar, borderWidth).append("\n");

    if (alignRight) {
      for (var line : sb.toString().split("\n")) {
        System.out.println("                    " + line);
      }
    } else {
      System.out.print(sb);
    }
  }

  private static String formatType(PlanetType type) {
    if (type == null) {
      return "não informado";
    }

    return switch (type) {
      case ROCK -> "rochoso";
      case GAS -> "gasoso";
      case ICE -> "gelado";
      case DWARF -> "anão";
    };
  }
}
