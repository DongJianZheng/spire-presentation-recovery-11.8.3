package com.spire.presentation.packages;

import java.util.Iterator;

public final class sprlnia {
   public static spralq spr_u2031_ = new spralq();

   public static void spr_u25A6__u2327__uFEFF__u2014_/* $VF was: spr▦⌧﻿— */(String s, sprdvia sprdvia) {
      sprioia sprioia;
      if (sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */((sprioia = new sprioia(s)).spr_u233C__u224B_/* $VF was: spr⌼≋ */(), '%') == -1) {
         if (sprraia.spr_u257A__u21C6__uFEFF__u2014_/* $VF was: spr╺⇆﻿— */(sprioia.spr_u233C__u224B_/* $VF was: spr⌼≋ */(), sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\n"), (short)4) == -1) {
            spr_u322D__u20DF__u2328__uFEFF__u2014_/* $VF was: spr㈭⃟⌨﻿— */(
                  sprioia.spr_u250E__u215D_/* $VF was: spr┎⅝ */(), sprioia.spr_u253E__u2023__uFEFF__u2014_/* $VF was: spr┾‣﻿— */(), sprdvia, sprioia.spr_u252A__u2247__uFEFF__u2014_/* $VF was: spr┪≇﻿— */()
               )
               .spr_u06E9__u2327__uFEFF__u2014_/* $VF was: spr۩⌧﻿— */(sprioia, sprdvia);
         }
      }
   }

   public static void spr_u257D__u2328__uFEFF__u2014_/* $VF was: spr╽⌨﻿— */(String s, sprdvia sprdvia) {
      sprioia sprioia;
      if (sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */((sprioia = new sprioia(s)).spr_u233C__u224B_/* $VF was: spr⌼≋ */(), '%') != -1) {
         throw new sprhria(400, sprapm.spr_u2156__u201C_/* $VF was: spr⅖“ */("?[\u0000T\u001a\\\u0012\u0015\u0006T\u0002]X"));
      }

      if (sprraia.spr_u257A__u21C6__uFEFF__u2014_/* $VF was: spr╺⇆﻿— */(sprioia.spr_u233C__u224B_/* $VF was: spr⌼≋ */(), sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\n"), (short)4) != -1) {
         throw new sprhria(400, sprapm.spr_u2156__u201C_/* $VF was: spr⅖“ */("?[\u0000T\u001a\\\u0012\u0015\u0006T\u0002]X"));
      }

      spr_u322D__u20DF__u2328__uFEFF__u2014_/* $VF was: spr㈭⃟⌨﻿— */(
            sprioia.spr_u250E__u215D_/* $VF was: spr┎⅝ */(), sprioia.spr_u253E__u2023__uFEFF__u2014_/* $VF was: spr┾‣﻿— */(), sprdvia, sprioia.spr_u252A__u2247__uFEFF__u2014_/* $VF was: spr┪≇﻿— */()
         )
         .spr_u253F__u2328__uFEFF__u2014_/* $VF was: spr┿⌨﻿— */(sprioia, sprdvia);
   }

   public static void spr_u322E__u20DE__u2328__uFEFF__u2014_/* $VF was: spr㈮⃞⌨﻿— */(sprdvia sprdvia) {
      synchronized (spr_u2031_) {
         Iterator iterator;
         for (Iterator iterator1 = iterator = sprdvia.spr_u2587__u2328__uFEFF__u2014_/* $VF was: spr▇⌨﻿— */().iterator(); iterator1.hasNext(); iterator1 = iterator) {
            spr_u25A6__u2327__uFEFF__u2014_/* $VF was: spr▦⌧﻿— */((String)iterator.next(), sprdvia);
         }
      }
   }

   public static void spr_u2157__u2328__uFEFF__u2014_/* $VF was: spr⅗⌨﻿— */(sprdvia sprdvia) {
      sprwvn sprwvn = new sprwvn();

      try {
         synchronized (spr_u2031_) {
            Iterator iterator1;
            Iterator iterator2 = iterator1 = sprdvia.spr_u2587__u2328__uFEFF__u2014_/* $VF was: spr▇⌨﻿— */().iterator();

            while (iterator2.hasNext()) {
               String s1 = (String)iterator1.next();
               iterator2 = iterator1;
               spr_u257D__u2328__uFEFF__u2014_/* $VF was: spr╽⌨﻿— */(s1, sprdvia);
               sprwvn.spr_u3028__u00AC_/* $VF was: spr〨¬ */(s1);
            }
         }
      } catch (RuntimeException runtimeexception) {
         Iterator iterator;
         Iterator iterator3 = iterator = sprwvn.iterator();

         while (iterator3.hasNext()) {
            String s = (String)iterator.next();
            iterator3 = iterator;
            spr_u2585__u2328__uFEFF__u2014_/* $VF was: spr▅⌨﻿— */(s, sprdvia);
         }

         throw runtimeexception;
      }
   }

   public static void spr_u257E__u2327__uFEFF__u2014_/* $VF was: spr╾⌧﻿— */(String s, sprdvia sprdvia) {
      synchronized (spr_u2031_) {
         spr_u257D__u2328__uFEFF__u2014_/* $VF was: spr╽⌨﻿— */(s, sprdvia);
      }
   }

   public static void spr_u252E__u2327__uFEFF__u2014_/* $VF was: spr┮⌧﻿— */(sprzqia sprzqia, sprwxia sprwxia) {
      synchronized (spr_u2031_) {
         Object object = null;
         spralq spralq = (spralq)spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprwxia.spr_u233E__u2534_/* $VF was: spr⌾┴ */());
         spralq.spr_u2527__u00AC_/* $VF was: spr┧¬ */(spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprwxia.spr_u253E__u2023__uFEFF__u2014_/* $VF was: spr┾‣﻿— */()));
         if (spralq.size() == 0) {
            spr_u2031_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(sprwxia.spr_u233E__u2534_/* $VF was: spr⌾┴ */());
         }

         sprzqia.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }
   }

   public static void spr_u2585__u2328__uFEFF__u2014_/* $VF was: spr▅⌨﻿— */(String s, sprdvia sprdvia) {
      synchronized (spr_u2031_) {
         spr_u25A6__u2327__uFEFF__u2014_/* $VF was: spr▦⌧﻿— */(s, sprdvia);
      }
   }

   public static sprzqia spr_u322D__u20DF__u2328__uFEFF__u2014_/* $VF was: spr㈭⃟⌨﻿— */(String s, int i, sprdvia sprdvia, boolean j) {
      sprdyia sprdyia = null;
      if ("*".equals(s)) {
         sprdyia = sprdyia.spr_u2031_;
      } else {
         sprdyia[] asprdyia1 = new sprdyia[1];
         boolean flag1 = true;
         asprdyia1[0] = sprdyia;
         sprdyia[] asprdyia = asprdyia1;
         boolean flag = !sprdyia.spr_u25D0__u2247__uFEFF__u2014_/* $VF was: spr◐≇﻿— */(s, asprdyia);
         sprdyia = asprdyia[0];
         if (flag) {
            try {
               sprhtia sprhtia;
               if ((sprhtia = spryvia.spr_u2522__u2327__uFEFF__u2014_/* $VF was: spr┢⌧﻿— */(s)) != null) {
                  sprdyia = sprhtia.spr_u233A__u2328__uFEFF__u2014_/* $VF was: spr⌺⌨﻿— */()[0];
               } else {
                  sprdyia = sprdyia.spr_u2031_;
               }
            } catch (RuntimeException runtimeexception) {
               sprdyia = sprdyia.spr_u2031_;
            }
         }
      }

      spralq spralq = null;
      if (spr_u2031_.containsKey(sprdyia)) {
         spralq = (spralq)spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprdyia);
      } else {
         spralq = new spralq();
         spr_u2031_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprdyia, spralq);
      }

      sprzqia sprzqia = null;
      if (spralq.containsKey(spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(i))) {
         return (sprzqia)spralq.spr_u2447__u00A9_/* $VF was: spr⑇© */(spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(i));
      }

      sprzqia = new sprzqia(sprdyia, i, (boolean)j);
      spralq.spr_u257A__u00AC_/* $VF was: spr╺¬ */(spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(i), sprzqia);
      return sprzqia;
   }
}
