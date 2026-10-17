package com.spire.presentation.packages;

import java.util.Iterator;

public class sprppia {
   private static final String spr_u203C_ = "dd MMM yyyy HH':'mm':'ss zz00";
   private String spr_u201D_;
   private sprzmja spr_u2031_ = new sprzmja();

   @Override
   public String toString() {
      sprghha sprghha;
      (sprghha = new sprghha()).spr_u253F__u2523_/* $VF was: spr┿┣ */(sprraia.spr_u2155__u21C6__uFEFF__u2014_/* $VF was: spr⅕⇆﻿— */(this.spr_u2590__u2247__uFEFF__u2014_/* $VF was: spr▐≇﻿— */()));
      if (this.spr_u25D1_/* $VF was: spr◑ */() != null && this.spr_u25D1_/* $VF was: spr◑ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
         boolean flag = false;
         Iterator iterator = this.spr_u25D1_/* $VF was: spr◑ */().iterator();

         while (iterator.hasNext()) {
            sprnyja sprnyja;
            if ((sprnyja = (sprnyja)iterator.next()).getValue() != null && sprnyja.getValue().toString().length() > 0) {
               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprxkr.spr_u2156__u201C_/* $VF was: spr⅖“ */("7j"));
               sprghha.spr_u2526__u21C7__uFEFF__u2014_/* $VF was: spr┦⇇﻿— */(sprnyja.getKey());
               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */("=");
               String s = sprnyja.getKey().toString();
               String s1 = sprnyja.getValue().toString();
               if ((!sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0013`\u001fb\u001ba\u001f").equals(s) || sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s1, ' ') == -1)
                     && !sprraia.spr_u2586__u21C6__uFEFF__u2014_/* $VF was: spr▆⇆﻿— */(s, "date")
                  ? (flag = false)
                  : (flag = true)) {
                  sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprxkr.spr_u2156__u201C_/* $VF was: spr⅖“ */("h"));
               }

               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(s1);
               if (flag) {
                  sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */("X"));
               }
            }
         }
      }

      return sprghha.toString();
   }

   public String spr_u2590__u2247__uFEFF__u2014_/* $VF was: spr▐≇﻿— */() {
      return this.spr_u201D_;
   }

   public sprppia() {
      this("attachment");
   }

   public boolean spr_u2531__u2328__uFEFF__u2014_/* $VF was: spr┱⌨﻿— */() {
      return sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(this.spr_u201D_, "inline", true, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) == 0;
   }

   public void spr_u2327__u2505_/* $VF was: spr⌧┅ */(String s) {
      this.spr_u2031_.spr_u2540__u222E__uFEFF__u2014_/* $VF was: spr╀∮﻿— */(sprxkr.spr_u2156__u201C_/* $VF was: spr⅖“ */("j#`/b+a/"), s);
   }

   public long spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u2031_.spr_u252E__u233A_/* $VF was: spr┮⌺ */("size")
         ? sprraja.spr_u251E__u2512_/* $VF was: spr┞┒ */(this.spr_u2031_.spr_u2243__u253B_/* $VF was: spr≃┻ */("size"))
         : spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(-1, 9);
   }

   public String spr_u2509__u2021_/* $VF was: spr┉‡ */() {
      return this.spr_u2031_.spr_u2243__u253B_/* $VF was: spr≃┻ */(sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0013`\u001fb\u001ba\u001f"));
   }

   @Override
   public int hashCode() {
      return this.toString().hashCode();
   }

   public void spr_u2527__u2328__uFEFF__u2014_/* $VF was: spr┧⌨﻿— */(sprgtja sprgtja) {
      if (sprgtja.spr_u2545__u2440__uFEFF__u2014_/* $VF was: spr╅⑀﻿— */(sprgtja, sprgtja.spr_u2042_)) {
         this.spr_u2031_.spr_u2540__u222E__uFEFF__u2014_/* $VF was: spr╀∮﻿— */("modification-date", sprgtja.spr_u21C6__u2030_/* $VF was: spr⇆‰ */("dd MMM yyyy HH':'mm':'ss zz00"));
      } else {
         this.spr_u2031_.spr_u252A__u00A9_/* $VF was: spr┪© */("modification-date");
      }
   }

   public sprgtja spr_u2046__u2328__uFEFF__u2014_/* $VF was: spr⁆⌨﻿— */() {
      return this.spr_u2031_.spr_u252E__u233A_/* $VF was: spr┮⌺ */(sprxkr.spr_u2156__u201C_/* $VF was: spr⅖“ */("8i+hgh+x/"))
         ? sprgtja.spr_u2542__u2440__uFEFF__u2014_/* $VF was: spr╂⑀﻿— */(
            this.spr_u2031_.spr_u2243__u253B_/* $VF was: spr≃┻ */(sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bi\u001bhWh\u001bx\u001f")), "dd MMM yyyy HH':'mm':'ss zz00", null
         )
         : sprgtja.spr_u2042_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public sprppia(String s) {
      if (s == null) {
         throw new sprkyja();
      }

      if (s.length() < 1) {
         throw new sprrpha();
      }

      this.spr_u2541__u258A_/* $VF was: spr╁▊ */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(-1, 9));

      try {
         if (sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s, ';') < 0) {
            this.spr_u201D_ = sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
         } else {
            String[] astring = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(s, ';');
            this.spr_u201D_ = sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(astring[0]);
            int i = 1;

            while (i < sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(astring).spr_u2031__u2013_/* $VF was: spr‱– */()) {
               this.spr_u251E__u2512_/* $VF was: spr┞┒ */(astring[i++]);
            }
         }
      } catch (RuntimeException runtimeexception) {
         throw new sprrpha();
      }
   }

   public void spr_u2541__u258A_/* $VF was: spr╁▊ */(long i) {
      if (i > -1L) {
         this.spr_u2031_.spr_u2540__u222E__uFEFF__u2014_/* $VF was: spr╀∮﻿— */("size", sprraja.spr_u2583__u2515_/* $VF was: spr▃┕ */(i));
      } else {
         this.spr_u2031_.spr_u252A__u00A9_/* $VF was: spr┪© */("size");
      }
   }

   @Override
   public boolean equals(Object object) {
      return this.spr_u2021__u2328__uFEFF__u2014_/* $VF was: spr‡⌨﻿— */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprppia.class));
   }

   public sprgtja spr_u322B__u20E1__u2501_/* $VF was: spr㈫⃡━ */() {
      return this.spr_u2031_.spr_u252E__u233A_/* $VF was: spr┮⌺ */("creation-date")
         ? sprgtja.spr_u2542__u2440__uFEFF__u2014_/* $VF was: spr╂⑀﻿— */(this.spr_u2031_.spr_u2243__u253B_/* $VF was: spr≃┻ */("creation-date"), "dd MMM yyyy HH':'mm':'ss zz00", null)
         : sprgtja.spr_u2042_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public void spr_u2026__u2512_/* $VF was: spr…┒ */(sprgtja sprgtja) {
      if (sprgtja.spr_u2545__u2440__uFEFF__u2014_/* $VF was: spr╅⑀﻿— */(sprgtja, sprgtja.spr_u2042_)) {
         this.spr_u2031_.spr_u2540__u222E__uFEFF__u2014_/* $VF was: spr╀∮﻿— */("creation-date", sprgtja.spr_u21C6__u2030_/* $VF was: spr⇆‰ */("dd MMM yyyy HH':'mm':'ss zz00"));
      } else {
         this.spr_u2031_.spr_u252A__u00A9_/* $VF was: spr┪© */("modification-date");
      }
   }

   public void spr_u224B__u2247__uFEFF__u2014_/* $VF was: spr≋≇﻿— */(String s) {
      if (s == null) {
         throw new sprkyja();
      }

      if (s.length() < 1) {
         throw new sprquha();
      }

      this.spr_u201D_ = s;
   }

   public sprgtja spr_u222D__u2328__uFEFF__u2014_/* $VF was: spr∭⌨﻿— */() {
      return this.spr_u2031_.spr_u252E__u233A_/* $VF was: spr┮⌺ */("modification-date")
         ? sprgtja.spr_u2542__u2440__uFEFF__u2014_/* $VF was: spr╂⑀﻿— */(this.spr_u2031_.spr_u2243__u253B_/* $VF was: spr≃┻ */("modification-date"), "dd MMM yyyy HH':'mm':'ss zz00", null)
         : sprgtja.spr_u2042_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public sprzmja spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_;
   }

   public void spr_u250B__u2247__uFEFF__u2014_/* $VF was: spr┋≇﻿— */(sprgtja sprgtja) {
      if (sprgtja.spr_u2545__u2440__uFEFF__u2014_/* $VF was: spr╅⑀﻿— */(sprgtja, sprgtja.spr_u2042_)) {
         this.spr_u2031_
            .spr_u2540__u222E__uFEFF__u2014_/* $VF was: spr╀∮﻿— */(sprxkr.spr_u2156__u201C_/* $VF was: spr⅖“ */("8i+hgh+x/"), sprgtja.spr_u21C6__u2030_/* $VF was: spr⇆‰ */("dd MMM yyyy HH':'mm':'ss zz00"));
      } else {
         this.spr_u2031_.spr_u252A__u00A9_/* $VF was: spr┪© */(sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bi\u001bhWh\u001bx\u001f"));
      }
   }

   public void spr_u2553__u2247__uFEFF__u2014_/* $VF was: spr╓≇﻿— */(boolean i) {
      if (i) {
         this.spr_u201D_ = "inline";
      } else {
         this.spr_u201D_ = "attachment";
      }
   }

   private boolean spr_u2021__u2328__uFEFF__u2014_(com.spire.presentation.packages.sprppia arg0) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprppia)(this)).toString();
         java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprppia)(arg0)).toString();
         boolean recoveredValue2 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
         if ((recoveredValue2 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   private void spr_u251E__u2512_(java.lang.String arg0) {
      if (arg0 == null) {
         return;
      } else {
         int recoveredValue0 = ((java.lang.String)(arg0)).length();
         if (recoveredValue0 >= 0) {
            java.lang.String[] recoveredValue1 = com.spire.presentation.packages.sprraia.spr_u224C__u201D_((java.lang.String)(arg0), (char)((char)61));
            java.lang.String[] recoveredValue2 = recoveredValue1;
            com.spire.presentation.packages.sprvvja recoveredValue3 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
            int recoveredValue4 = ((com.spire.presentation.packages.sprvvja)(recoveredValue3)).spr_u2031__u2013_();
            if (recoveredValue4 != 2) {
               com.spire.presentation.packages.sprrpha recoveredValue6 = new com.spire.presentation.packages.sprrpha();
               throw recoveredValue6;
            } else {
               com.spire.presentation.packages.sprzmja recoveredValue7 = this.spr_u2031_;
               java.lang.String recoveredValue8 = recoveredValue2[0];
               java.lang.String recoveredValue9 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue8));
               java.lang.String recoveredValue10 = recoveredValue2[1];
               java.lang.String recoveredValue11 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue10));
               ((com.spire.presentation.packages.sprzmja)(recoveredValue7)).spr_u2533__u2444_((java.lang.String)(recoveredValue9), (java.lang.String)(recoveredValue11));
               return;
            }
         } else {
            return;
         }
      }
   }
}
