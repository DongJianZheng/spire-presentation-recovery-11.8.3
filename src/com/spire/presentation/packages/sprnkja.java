package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.List;

public class sprnkja {
   public final sprktja spr_u201D_;

   public List<Float> spr_u2020_;
   public List<sprgoja> spr_u2026_;
   public sprgoja spr_u203C_;
   public float spr_u2031_;

   public sprnkja(sprktja sprktja) {
      this.spr_u201D_ = sprktja;
      this.spr_u2026_ = new ArrayList<>();
      this.spr_u2020_ = new ArrayList<>();
      this.spr_u203C_ = null;
      this.spr_u2031_ = 0.0F;
   }

   @Override
   public String toString() {
      String s = new StringBuilder()
         .insert(0, sprvao.spr_u2156__u201C_/* $VF was: spr⅖“ */("3A1Me\b(A;\\7\u0015"))
         .append(this.spr_u2031_)
         .append(sprvlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("9`xvj4n}}`qqj.9"))
         .toString();

      int i;
      for (int j = i = 0; j < this.spr_u2020_.size(); j = i) {
         StringBuilder stringbuilder = new StringBuilder().insert(0, s).append(i).append("-").append(this.spr_u2020_.get(i));
         i++;
         s = stringbuilder.append(" ").toString();
      }

      return s;
   }
}
