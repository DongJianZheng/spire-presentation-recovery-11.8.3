package com.spire.presentation.packages;

public final class sprlvaa extends sprhsaa {
   public short spr_u2156__u3181_/* $VF was: spr⅖ㆁ */() {
      sprspaa sprspaa = this.spr_u203C_.spr_u2512__u3181_/* $VF was: spr┒ㆁ */();

      short a;
      for (short short2 = a = 0; short2 < sprspaa.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); short2 = ++a) {
         if (sprspaa.spr_u2534_/* $VF was: spr┴ */(a) == this) {
            return a;
         }
      }

      return 0;
   }

   public sprlvaa(sprrraa sprrraa, sprhsaa sprhsaa) throws Exception {
      super(sprrraa, sprhsaa);
   }

   public sprlvaa(sprrraa sprrraa, String s) throws Exception {
      this(sprrraa, new sprgfja(s, 3, 1), true);
   }

   public sprlvaa(sprrraa sprrraa, spreen spreen, boolean i) throws Exception {
      super(sprrraa, spreen, (boolean)i);
   }

   @Override
   public String spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return new StringBuilder().insert(0, sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u000fS!")).append(Short.toString(this.spr_u2156__u3181_/* $VF was: spr⅖ㆁ */())).toString();
   }

   public sprlvaa(sprrraa sprrraa, spripaa spripaa) throws Exception {
      super(sprrraa, spripaa);
   }

   public sprlvaa(sprrraa sprrraa, sprvkja sprvkja) throws Exception {
      this(sprrraa, new spretaa(sprvkja));
   }

   public sprlvaa(sprrraa sprrraa, spreen spreen) throws Exception {
      super(sprrraa, spreen);
   }

   public sprlvaa(sprrraa sprrraa, sprznja sprznja) throws Exception {
      this(sprrraa, new sprwsaa(sprznja));
   }
}
