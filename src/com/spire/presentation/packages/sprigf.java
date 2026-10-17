package com.spire.presentation.packages;

import java.util.Iterator;


import com.spire.presentation.packages.spraen;
import com.spire.presentation.packages.sprahf;
import com.spire.presentation.packages.sprcen;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprfbf;
import com.spire.presentation.packages.sprfdn;
import com.spire.presentation.packages.sprhgm;
import com.spire.presentation.packages.sprhmm;
import com.spire.presentation.packages.sprjye;
import com.spire.presentation.packages.sprjze;
import com.spire.presentation.packages.sprkdf;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprlvm;
import com.spire.presentation.packages.sprmxn;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprsbj;
import com.spire.presentation.packages.sprsdm;
import com.spire.presentation.packages.sprsff;
import com.spire.presentation.packages.spruqm;
import java.util.HashSet;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Date;
import java.util.Set;

public class sprigf {
   public int spr_u201C_;
   private sprkdf spr_u2018_;
   private Set spr_u2020_;
   public int spr_u2026_;
   public sprrvm spr_u203C_;
   private Set spr_u201D_;
   private Set spr_u2031_;

   public sprjze spr_u2528__u201D_/* $VF was: spr┨” */(Exception exception) throws sprahf {
      return exception instanceof sprsff
         ? this.spr_u2328__u201D_/* $VF was: spr⌨” */(2, ((sprsff)exception).spr_u2583__u201D_/* $VF was: spr▃” */(), exception.getMessage())
         : this.spr_u2328__u201D_/* $VF was: spr⌨” */(2, 1073741824, exception.getMessage());
   }

   public sprjze spr_u2328__u201D_/* $VF was: spr⌨” */(int i, int j, String s) throws sprahf {
      this.spr_u2026_ = i;
      this.spr_u203C_ = new sprrvm();
      this.spr_u2507__u2021_/* $VF was: spr┇‡ */(j);
      if (s != null) {
         this.spr_u25D0__u201D_/* $VF was: spr◐” */(s);
      }

      sprhmm sprhmm = this.spr_u246B__u2021_/* $VF was: spr⑫‡ */();
      sprsdm sprsdm = new sprsdm(sprhmm, null);

      try {
         return new sprjze(sprsdm);
      } catch (IOException ioexception) {
         throw new sprahf(
            sprmxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a`\u001cs\rw\u001d2\u001bs\u001d~\u00002\u001f}\u000b\u007f\u0018f\rw\u001d2\u000bw\nb\u0016|\nwX")
         );
      }
   }

   public sprjze spr_u2580__u222D_/* $VF was: spr▀∭ */(sprfbf sprfbf, BigInteger biginteger, Date date) throws sprahf {
      try {
         return this.spr_u252E__u222D_/* $VF was: spr┮∭ */(sprfbf, biginteger, date, sprsbj.spr_u2156__u201C_/* $VF was: spr⅖“ */("goMmIkApF?gtIf"));
      } catch (Exception exception) {
         return this.spr_u2528__u201D_/* $VF was: spr┨” */(exception);
      }
   }

   public sprigf(sprkdf sprkdf, Set set, Set set1) {
      this(sprkdf, set, set1, null);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 5;
      int k1 = (2 ^ 5) << 3 ^ 5;
      int l1 = 3 << 3 ^ 2 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprjze spr_u253D__u222E_/* $VF was: spr┽∮ */(sprfbf sprfbf, BigInteger biginteger, Date date) throws sprahf {
      return this.spr_u252E__u222D_/* $VF was: spr┮∭ */(sprfbf, biginteger, date, null);
   }

   public sprjze spr_u215C__u222D_/* $VF was: spr⅜∭ */(sprfbf sprfbf, BigInteger biginteger, Date date, String s, sprhgm sprhgm) throws sprahf {
      if (date == null) {
         throw new sprsff(sprmxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("-z\u001c2\r{\u0014wYa\u0016g\u000bq\u001c2\u0010aY|\u0016fYs\u000fs\u0010~\u0018p\u0015wW"), 512);
      }

      sprfbf.spr_u2524__u201D_/* $VF was: spr┤” */(this.spr_u2020_, this.spr_u201D_, this.spr_u2031_);
      this.spr_u2026_ = 0;
      this.spr_u203C_ = new sprrvm();
      if (s != null) {
         this.spr_u25D0__u201D_/* $VF was: spr◐” */(s);
      }

      sprhmm sprhmm = this.spr_u246B__u2021_/* $VF was: spr⑫‡ */();

      sprlvm sprlvm;
      try {
         sprlvm = this.spr_u2018_.spr_u2529__u222E_/* $VF was: spr┩∮ */(sprfbf, biginteger, date, sprhgm).spr_u00AC__u2021_/* $VF was: spr¬‡ */().spr_u2509__u201D_/* $VF was: spr┉” */();
      } catch (sprahf sprahf) {
         throw sprahf;
      } catch (Exception exception) {
         throw new sprahf(sprsbj.spr_u2156__u201C_/* $VF was: spr⅖“ */("KArMl\\~Eo\bkGtMq\bmM|Mv^zL?K~FqGk\b}M?KpFiMm\\zL?\\p\b\\Gq\\zFkaqNp"), exception);
      }

      try {
         sprco[] asprco = new sprco[2];
         boolean flag = true;
         asprco[0] = sprhmm.spr_u201C_/* $VF was: spr“ */();
         asprco[1] = sprlvm.spr_u201C_/* $VF was: spr“ */();
         return new sprjze(new sprfdn(asprco));
      } catch (IOException ioexception) {
         throw new sprahf(
            sprmxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a`\u001cs\rw\u001d2\u001bs\u001d~\u00002\u001f}\u000b\u007f\u0018f\rw\u001d2\u000bw\nb\u0016|\nwX")
         );
      }
   }

   public sprjze spr_u252E__u222D_/* $VF was: spr┮∭ */(sprfbf sprfbf, BigInteger biginteger, Date date, String s) throws sprahf {
      return this.spr_u215C__u222D_/* $VF was: spr⅜∭ */(sprfbf, biginteger, date, s, null);
   }

   public sprigf(sprkdf sprkdf, Set set, Set set1, Set set2) {
      this.spr_u2018_ = sprkdf;
      this.spr_u2020_ = this.spr_u2247__u201D_/* $VF was: spr≇” */(set);
      this.spr_u201D_ = this.spr_u2247__u201D_/* $VF was: spr≇” */(set1);
      this.spr_u2031_ = this.spr_u2247__u201D_/* $VF was: spr≇” */(set2);
      this.spr_u203C_ = new sprrvm();
   }

   public sprigf(sprkdf sprkdf, Set set) {
      this(sprkdf, set, null, null);
   }

   private Set spr_u2247__u201D_(Set arg0) {
      if (arg0 == null) {
         return arg0;
      } else {
         HashSet var2 = new HashSet(arg0.size());
         Iterator var3 = arg0.iterator();

         while(var3.hasNext()) {
            Object var4;
            if ((var4 = var3.next()) instanceof String) {
               var2.add(new sprlem((String)var4));
            } else {
               var2.add(var4);
            }
         }

         return var2;
      }
   }

   private /* synthetic */ void spr_u25D0__u201D_(String arg0) {
        this.spr_u203C_.spr_u2153__u2502_((sprco)new spraen(arg0));
    }

   private /* synthetic */ sprhmm spr_u246B__u2021_() {
        sprrvm sprrvm2 = new sprrvm();
        sprrvm2.spr_u2153__u2502_((sprco)new sprktm((long)this.spr_u2026_));
        if (this.spr_u203C_.spr_u2339_() > 0) {
            sprrvm2.spr_u2153__u2502_((sprco)spruqm.spr_u2531__u201C_((Object)new sprcen(this.spr_u203C_)));
        }
        if (this.spr_u201C_ != 0) {
            sprjye sprjye2 = new sprjye(this.spr_u201C_);
            sprrvm2.spr_u2153__u2502_((sprco)sprjye2);
        }
        return sprhmm.spr_u2531__u201C_((Object)new sprcen(sprrvm2));
    }

   private void spr_u2507__u2021_(int arg0) {
      int recoveredValue0 = this.spr_u201C_;
      int recoveredValue1 = (recoveredValue0 | arg0);
      this.spr_u201C_ = recoveredValue1;
      return;
   }
}
