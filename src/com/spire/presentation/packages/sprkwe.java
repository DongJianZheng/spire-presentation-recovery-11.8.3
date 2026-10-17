package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprkwe {
   private final int spr_u203C_;
   private final InputStream spr_u201D_;
   private final byte[][] spr_u2031_;

   public spra spr_u25A0__u222B_/* $VF was: spr■∫ */(boolean i, int j) throws IOException {
      if (this.spr_u201D_ instanceof sprxre) {
         if (!i) {
            throw new IOException(
               sprjxq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0010(\u001d#\u001f/\u0017/\r#Y*\u001c(\u001e2\u0011f\t4\u0010+\u00102\u00100\u001cf\u001c(\u001a)\u001d/\u0017!Y#\u0017%\u00163\u00172\u001c4\u001c\""
               )
            );
         } else {
            return this.spr_u232C__u222B_/* $VF was: spr⌬∫ */(j);
         }
      } else {
         if (i) {
            switch (j) {
               case 4:
                  return new sprfue(this);
               case 16:
                  return new sprvle(this);
               case 17:
                  return new sprpme(this);
            }
         } else {
            switch (j) {
               case 4:
                  return new sprjne((sprzre)this.spr_u201D_);
               case 16:
                  throw new sprwue(
                     sprjxq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\n#\r5Y+\f5\rf\f5\u001cf\u001a)\u00175\r4\f%\r#\u001df\u001c(\u001a)\u001d/\u0017!Yn\n#\u001cf!hO\u007fIfAhHwWwV~WwKhHo"
                     )
                  );
               case 17:
                  throw new sprwue(
                     sprqlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "A<C,W7Q<Ay_,A-\u0012,A<\u0012:]7A-@,Q-W=\u0012<\\:]=[7Uy\u001a*W<\u0012\u0001\u001co\u000bi\u0012a\u001c`\u001ch\u001da\u001ch\u0002w\u0003p"
                     )
                  );
            }
         }

         throw new RuntimeException(sprqlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("[4B5[:[-\u0012-S>U0\\>\u00127]-\u00120_)^<_<\\-W="));
      }
   }

   public spra spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */() throws IOException {
      int i;
      if ((i = this.spr_u201D_.read()) == -1) {
         return null;
      }

      this.spr_u252B__u222B_/* $VF was: spr┫∫ */(false);
      int j = sprgle.spr_u2586__u21C6_/* $VF was: spr▆⇆ */(this.spr_u201D_, i);
      boolean flag = (i & 32) != 0;
      int k;
      if ((k = sprgle.spr_u2585__u222B_/* $VF was: spr▅∫ */(this.spr_u201D_, this.spr_u203C_)) < 0) {
         if (!flag) {
            throw new IOException(
               sprjxq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0010(\u001d#\u001f/\u0017/\r#Y*\u001c(\u001e2\u0011f\t4\u0010+\u00102\u00100\u001cf\u001c(\u001a)\u001d/\u0017!Y#\u0017%\u00163\u00172\u001c4\u001c\""
               )
            );
         } else {
            sprxre sprxre = new sprxre(this.spr_u201D_, this.spr_u203C_);
            sprkwe sprkwe = new sprkwe(sprxre, this.spr_u203C_);
            if ((i & 64) != 0) {
               return new sprbse(j, sprkwe);
            } else {
               return (i & 128) != 0 ? new sprppe(true, j, sprkwe) : sprkwe.spr_u232C__u222B_/* $VF was: spr⌬∫ */(j);
            }
         }
      } else {
         sprzre sprzre = new sprzre(this.spr_u201D_, k);
         if ((i & 64) != 0) {
            return new sprgwe(flag, j, sprzre.spr_u21C7_/* $VF was: spr⇇ */());
         }

         if ((i & 128) != 0) {
            return new sprppe(flag, j, new sprkwe(sprzre));
         }

         if (flag) {
            switch (j) {
               case 4:
                  return new sprfue(new sprkwe(sprzre));
               case 8:
                  return new sprxqe(new sprkwe(sprzre));
               case 16:
                  return new sprvle(new sprkwe(sprzre));
               case 17:
                  return new sprpme(new sprkwe(sprzre));
               default:
                  throw new IOException(
                     new StringBuilder()
                        .insert(0, sprqlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("G7Y7].\\yF8Uy"))
                        .append(j)
                        .append(sprjxq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y#\u0017%\u00163\u00172\u001c4\u001c\""))
                        .toString()
                  );
            }
         } else {
            switch (j) {
               case 4:
                  return new sprjne(sprzre);
               default:
                  try {
                     return sprgle.spr_u250F__u222B_/* $VF was: spr┏∫ */(j, sprzre, this.spr_u2031_);
                  } catch (IllegalArgumentException illegalargumentexception) {
                     throw new sprwue(sprqlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(":]+@,B-W=\u0012*F+W8_yV<F<Q-W="), illegalargumentexception);
                  }
            }
         }
      }
   }

   public sprvva spr_u2154__u222B_/* $VF was: spr⅔∫ */(boolean i, int j) throws IOException {
      if (!i) {
         sprzre sprzre = (sprzre)this.spr_u201D_;
         return new sprhse(false, j, new sprlqe(sprzre.spr_u21C7_/* $VF was: spr⇇ */()));
      } else {
         sprlre sprlre = this.spr_u2581__u21C6_/* $VF was: spr▁⇆ */();
         if (this.spr_u201D_ instanceof sprxre) {
            return sprlre.spr_u2339_/* $VF was: spr⌹ */() == 1
               ? new sprdpe(true, j, sprlre.spr_u2534_/* $VF was: spr┴ */(0))
               : new sprdpe(false, j, sprele.spr_u25A9__u21C6_/* $VF was: spr▩⇆ */(sprlre));
         } else {
            return sprlre.spr_u2339_/* $VF was: spr⌹ */() == 1
               ? new sprhse(true, j, sprlre.spr_u2534_/* $VF was: spr┴ */(0))
               : new sprhse(false, j, sprzve.spr_u25A9__u21C6_/* $VF was: spr▩⇆ */(sprlre));
         }
      }
   }

   public sprkwe(InputStream inputstream) {
      this(inputstream, sprcme.spr_u2594__u21C6_/* $VF was: spr▔⇆ */(inputstream));
   }

   public sprkwe(InputStream inputstream, int i) {
      this.spr_u201D_ = inputstream;
      this.spr_u203C_ = i;
      byte[][] abyte = new byte[11][];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }

   public sprlre spr_u2581__u21C6_/* $VF was: spr▁⇆ */() throws IOException {
      sprlre sprlre = new sprlre();
      sprkwe sprkwe = this;

      spra spra;
      while ((spra = sprkwe.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) != null) {
         if (spra instanceof sprdd) {
            sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(((sprdd)spra).spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */());
            sprkwe = this;
         } else {
            sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(spra.spr_u201C_/* $VF was: spr“ */());
            sprkwe = this;
         }
      }

      return sprlre;
   }

   public spra spr_u232C__u222B_/* $VF was: spr⌬∫ */(int i) throws IOException {
      switch (i) {
         case 4:
            return new sprfue(this);
         case 8:
            return new sprxqe(this);
         case 16:
            return new sprsle(this);
         case 17:
            return new sprone(this);
         default:
            throw new sprwue(
               new StringBuilder()
                  .insert(
                     0, sprjxq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f(\u0012(\u00161\u0017f;\u0003+f\u0016$\u0013#\u001a2Y#\u0017%\u00163\u00172\u001c4\u001c\"CfI>")
                  )
                  .append(Integer.toHexString(i))
                  .toString()
            );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4;
      int l1 = (2 ^ 5) << 4 ^ 2 << 1;
      int i2 = 3 << 3 ^ 4;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprkwe(byte[] abyte) {
      this(new ByteArrayInputStream(abyte), abyte.length);
   }

   private void spr_u252B__u222B_(boolean arg0) {
      java.io.InputStream recoveredValue0 = this.spr_u201D_;
      boolean recoveredValue1 = (recoveredValue0 instanceof com.spire.presentation.packages.sprxre);
      if ((recoveredValue1 ? 1 : 0) == 0) {
         return;
      } else {
         java.io.InputStream recoveredValue2 = this.spr_u201D_;
         com.spire.presentation.packages.sprxre recoveredValue3 = (com.spire.presentation.packages.sprxre)(recoveredValue2);
         ((com.spire.presentation.packages.sprxre)(recoveredValue3)).spr_u00AC__u222C_((boolean)(arg0));
         return;
      }
   }
}
