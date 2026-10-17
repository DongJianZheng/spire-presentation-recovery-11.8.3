package com.spire.presentation.packages;


import com.spire.presentation.packages.sprama;
import com.spire.presentation.packages.sprd;
import com.spire.presentation.packages.sprhpa;
import com.spire.presentation.packages.sprmva;
import com.spire.presentation.packages.sprrica;
import com.spire.presentation.packages.sprzofa;
import com.spire.presentation.packages.sprzra;
import java.security.SecureRandom;

public class sprwua extends sprama implements sprd {
   @Override
   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2026_.length;
   }

   public sprwua(int[] aint) {
      super(aint);
      this.spr_uFE3C__u2020_/* $VF was: spr︼† */();
   }

   @Override
   public sprama spr_u222C_/* $VF was: spr∬ */(sprama sprama, int i) {
      if (i == 2048) {
         sprama spramax;
         (spramax = (sprama)sprama.clone()).spr_u2557__u2020_/* $VF was: spr╗† */(2048);
         return new sprmva(spramax).spr_u2030__u2020_/* $VF was: spr‰† */(this).spr_u2247_/* $VF was: spr≇ */();
      } else {
         return super.spr_u222C_/* $VF was: spr∬ */(sprama, i);
      }
   }

   @Override
   public int[] spr_u232D_/* $VF was: spr⌭ */() {
      int i;
      int[] aint1 = new int[i = this.spr_u2026_.length];
      boolean flag = true;
      int[] aint = aint1;
      int j = 0;

      int k;
      for (int l = k = 0; l < i; l = ++k) {
         if (this.spr_u2026_[k] == 1) {
            aint[j++] = k;
         }
      }

      return sprzra.spr_u250E__u2021_/* $VF was: spr┎‡ */(aint, j);
   }

   public sprwua(sprama sprama) {
      this(sprama.spr_u2026_);
   }

   public static sprwua spr_u2440__u2020_/* $VF was: spr⑀† */(int i, int j, int k, SecureRandom securerandom) {
      int[] aint = sprhpa.spr_u2530__u2021_/* $VF was: spr┰‡ */(i, j, k, securerandom);
      return new sprwua(aint);
   }

   public sprwua(int i) {
      super(i);
      this.spr_uFE3C__u2020_/* $VF was: spr︼† */();
   }

   public static sprwua spr_u00AE__u2020_/* $VF was: spr®† */(int i, SecureRandom securerandom) {
      sprwua sprwua = new sprwua(i);

      int j;
      for (int k = j = 0; k < i; k = j) {
         int[] aint = sprwua.spr_u2026_;
         int l = j;
         int i1 = securerandom.nextInt(3) - 1;
         j++;
         aint[l] = i1;
      }

      return sprwua;
   }

   @Override
   public int[] spr_u224B_/* $VF was: spr≋ */() {
      int i;
      int[] aint1 = new int[i = this.spr_u2026_.length];
      boolean flag = true;
      int[] aint = aint1;
      int j = 0;

      int k;
      for (int l = k = 0; l < i; l = ++k) {
         if (this.spr_u2026_[k] == -1) {
            aint[j++] = k;
         }
      }

      return sprzra.spr_u250E__u2021_/* $VF was: spr┎‡ */(aint, j);
   }

   private /* synthetic */ void spr_uFE3C__u2020_() {
        int n;
        int n2 = n = 0;
        while (n2 != this.spr_u2026_.length) {
            int n3 = this.spr_u2026_[n];
            if (n3 < -1 || n3 > 1) {
                throw new IllegalStateException(new StringBuilder().insert(0, sprrica.spr_u2156__u201C_((String)"k1N8E<N}T<N(Gg\u0002")).append(n3).append(sprzofa.spr_u2156__u201C_((String)"=R|\u0007b\u00061\u0010tR~\u001ctR~\u00141\t<C=R!^1Cl")).toString());
            }
            n2 = ++n;
        }
    }
}
