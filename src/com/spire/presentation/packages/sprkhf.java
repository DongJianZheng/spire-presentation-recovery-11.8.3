package com.spire.presentation.packages;

import java.util.HashSet;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class sprkhf {
   private sprri spr_u2026_;
   private List<spren> spr_u203C_ = new ArrayList<>();
   private byte[] spr_u201D_;
   private final sprjj spr_u2031_;

   public sprfbf spr_u258A__u222C_/* $VF was: spr▊∬ */(spregf spregf, BigInteger biginteger) throws sprahf, IOException {
      sprkgf[] asprkgf = this.spr_u00AE__u222C_/* $VF was: spr®∬ */();
      byte[] abyte = this.spr_u2026_.spr_u00AE__uFEFF__u2014_/* $VF was: spr®﻿— */(this.spr_u2031_, asprkgf);
      return spregf.spr_u2538__u222E_/* $VF was: spr┸∮ */(this.spr_u2031_.spr_u250C_/* $VF was: spr┌ */(), abyte, biginteger);
   }

   public sprbff spr_u2514__u222D_/* $VF was: spr└∭ */(sprjze sprjze) throws sprahf, spruef {
      sprkgf[] asprkgf;
      if ((asprkgf = this.spr_u00AE__u222C_/* $VF was: spr®∬ */()).length != 1) {
         throw new spruef(spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("L<M=H9M,\u0001;D-T*D-\u0001!@:IiU;D,RiG&T'E"));
      } else {
         byte[] abyte = this.spr_u2026_.spr_u00AE__uFEFF__u2014_/* $VF was: spr®﻿— */(this.spr_u2031_, asprkgf);
         if (sprjze.spr_u2591__u201D_/* $VF was: spr░” */() != 0) {
            throw new sprahf(
               new StringBuilder()
                  .insert(0, sprkfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fx\b\u000b*N+[7E+NxN*Y7YxX,J,^+\u0011x"))
                  .append(sprjze.spr_u21A1__u2021_/* $VF was: spr↡‡ */())
                  .toString()
            );
         } else {
            sprzhm sprzhm;
            if (!(sprzhm = sprjze.spr_u250A__u2021_/* $VF was: spr┊‡ */().spr_u222C__u201D_/* $VF was: spr∬” */().spr_u2509__u201D_/* $VF was: spr┉” */())
               .spr_u2513__u2022_/* $VF was: spr┓• */()
               .spr_u2541__u2013_/* $VF was: spr╁– */()
               .equals(this.spr_u2031_.spr_u250C_/* $VF was: spr┌ */())) {
               throw new spruef(spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("=H$DiR=@$QiH$Q;H'UiG&SiV;N'Fi@%F&S U!L"));
            } else if (!sproze.spr_u2520__u201D_/* $VF was: spr┠” */(sprzhm.spr_u2513__u2022_/* $VF was: spr┓• */().spr_u2532__u21C7_/* $VF was: spr┲⇇ */(), abyte)) {
               throw new spruef(sprkfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("_1F=\u000b+_9F(\u000b1F(Y1E,\u000b>D*\u000b/Y7E?\u000b*D7_xC9X0"));
            } else {
               return asprkgf[0].spr_u201D__u222C_/* $VF was: spr”∬ */() == 1
                  ? new sprbff(new sprrgm(null, null, sprjze.spr_u250A__u2021_/* $VF was: spr┊‡ */().spr_u00AC__u2021_/* $VF was: spr¬‡ */().spr_u2509__u201D_/* $VF was: spr┉” */()), this.spr_u2031_)
                  : new sprbff(
                     new sprrgm(
                        this.spr_u2031_.spr_u250C_/* $VF was: spr┌ */(),
                        asprkgf,
                        sprjze.spr_u250A__u2021_/* $VF was: spr┊‡ */().spr_u00AC__u2021_/* $VF was: spr¬‡ */().spr_u2509__u201D_/* $VF was: spr┉” */()
                     ),
                     this.spr_u2031_
                  );
            }
         }
      }
   }

   public void spr_u3028__u222C_/* $VF was: spr〨∬ */(List<spren> list) {
      this.spr_u203C_.addAll(list);
   }

   public void spr_u246B__u222D_/* $VF was: spr⑫∭ */(sprtyl sprtyl) throws IOException {
      OutputStream outputstream = this.spr_u2031_.spr_u233C_/* $VF was: spr⌼ */();
      outputstream.write(sprtyl.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
      outputstream.close();
      this.spr_u201D_ = this.spr_u2031_.spr_u2525_/* $VF was: spr┥ */();
   }

   public List<sprbff> spr_u2020__u222C_/* $VF was: spr†∬ */(sprjze sprjze) throws sprahf, spruef {
      sprkgf[] asprkgf = this.spr_u00AE__u222C_/* $VF was: spr®∬ */();
      byte[] abyte = this.spr_u2026_.spr_u00AE__uFEFF__u2014_/* $VF was: spr®﻿— */(this.spr_u2031_, asprkgf);
      if (sprjze.spr_u2591__u201D_/* $VF was: spr░” */() != 0) {
         throw new sprahf(
            new StringBuilder()
               .insert(0, spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u001aqiS,R9N'R,\u0001,S;N;\u0001:U(U<Rs\u0001"))
               .append(sprjze.spr_u21A1__u2021_/* $VF was: spr↡‡ */())
               .toString()
         );
      }

      sprzhm sprzhm;
      if (!(sprzhm = sprjze.spr_u250A__u2021_/* $VF was: spr┊‡ */().spr_u222C__u201D_/* $VF was: spr∬” */().spr_u2509__u201D_/* $VF was: spr┉” */())
         .spr_u2513__u2022_/* $VF was: spr┓• */()
         .spr_u2541__u2013_/* $VF was: spr╁– */()
         .equals(this.spr_u2031_.spr_u250C_/* $VF was: spr┌ */())) {
         throw new spruef(sprkfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("_1F=\u000b+_9F(\u000b1F(Y1E,\u000b>D*\u000b/Y7E?\u000b9G?D*B,C5"));
      }

      if (!sproze.spr_u2520__u201D_/* $VF was: spr┠” */(sprzhm.spr_u2513__u2022_/* $VF was: spr┓• */().spr_u2532__u21C7_/* $VF was: spr┲⇇ */(), abyte)) {
         throw new spruef(spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("=H$DiR=@$QiH$Q;H'UiG&SiV;N'FiS&N=\u0001!@:I"));
      }

      sprlvm sprlvm = sprjze.spr_u250A__u2021_/* $VF was: spr┊‡ */().spr_u00AC__u2021_/* $VF was: spr¬‡ */().spr_u2509__u201D_/* $VF was: spr┉” */();
      ArrayList arraylist = new ArrayList();
      if (asprkgf.length == 1 && asprkgf[0].spr_u201D__u222C_/* $VF was: spr”∬ */() == 1) {
         arraylist.add(new sprbff(new sprrgm(null, null, sprlvm), this.spr_u2031_));
         return arraylist;
      }

      sprbff[] asprbff1 = new sprbff[asprkgf.length];
      boolean flag = true;
      sprbff[] asprbff = asprbff1;

      int i;
      for (int j = i = 0; j != asprkgf.length; j = i) {
         sprqgf[] asprqgf = this.spr_u2026_.spr_u251A__uFEFF__u2014_/* $VF was: spr┚﻿— */(this.spr_u2031_, asprkgf[i], i);
         int l = asprkgf[i].spr_u2031_;
         sprbff sprbff = new sprbff(new sprrgm(this.spr_u2031_.spr_u250C_/* $VF was: spr┌ */(), asprqgf, sprlvm), this.spr_u2031_);
         i++;
         asprbff[l] = sprbff;
      }

      for (int k = i = 0; k != asprkgf.length; k = i) {
         arraylist.add(asprbff[i++]);
      }

      return arraylist;
   }

   public sprfbf spr_u232C__u222C_/* $VF was: spr⌬∬ */(spregf spregf) throws sprahf, IOException {
      sprkgf[] asprkgf = this.spr_u00AE__u222C_/* $VF was: spr®∬ */();
      byte[] abyte = this.spr_u2026_.spr_u00AE__uFEFF__u2014_/* $VF was: spr®﻿— */(this.spr_u2031_, asprkgf);
      return spregf.spr_u2592__u222D_/* $VF was: spr▒∭ */(this.spr_u2031_.spr_u250C_/* $VF was: spr┌ */(), abyte);
   }

   public sprkhf(sprjj sprjj) {
      this.spr_u2026_ = new sprtxe();
      this.spr_u2031_ = sprjj;
   }

   public void spr_u250A__u222C_/* $VF was: spr┊∬ */(spren spren) {
      this.spr_u203C_.add(spren);
   }

   private sprkgf[] spr_u00AE__u222C_() {
      List var1;
      sprkgf[] var10000 = new sprkgf[(var1 = sprohf.spr_u2242__u222C_(this.spr_u2031_, this.spr_u203C_, this.spr_u201D_)).size()];
      boolean var10002 = true;
      sprkgf[] var2 = var10000;
      HashSet var3 = new HashSet();

      int var4;
      for(int var10 = var4 = 0; var10 != this.spr_u203C_.size(); var10 = var4) {
         if (this.spr_u203C_.get(var4) instanceof sprodf) {
            var3.add((sprodf)this.spr_u203C_.get(var4));
         }

         ++var4;
      }

      for(int var11 = var4 = 0; var11 != var1.size(); var11 = var4) {
         byte[] var5 = ((sprpye)var1.get(var4)).spr_u2031_;
         spren var6;
         if ((var6 = (spren)this.spr_u203C_.get(((sprpye)var1.get(var4)).spr_u201D_)) instanceof sprodf) {
            List var8 = ((sprodf)var6).spr_u244A__u222C_(this.spr_u2031_, this.spr_u201D_);
            int var10004 = ((sprpye)var1.get(var4)).spr_u201D_;
            byte[][] var10006 = new byte[var8.size()][];
            boolean var10008 = true;
            var2[var4] = new sprkgf(var10004, (byte[][])var8.toArray(var10006), (sprmaf)null);
         } else {
            var2[var4] = new sprkgf(((sprpye)var1.get(var4)).spr_u201D_, var5, (sprmaf)null);
         }

         ++var4;
      }

      return var2;
   }
}
