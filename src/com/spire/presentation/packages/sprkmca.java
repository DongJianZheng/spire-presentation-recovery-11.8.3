package com.spire.presentation.packages;

import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;

public class sprkmca implements sprzga {
   public ArrayList spr_u2031_ = new ArrayList();

   @Override
   public sprtca iterator() {
      return null;
   }

   public void spr_u2501__u2157_/* $VF was: spr━⅗ */(sprhdn sprhdn, sprdpz sprdpz) {
      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = a) {
         ((sprppca)this.spr_u2031_.get(a)).spr_u2502__u2157_/* $VF was: spr│⅗ */(sprhdn, a++ + 1, sprdpz);
      }
   }

   public void spr_u232D__u2158_/* $VF was: spr⌭⅘ */(sprqkz sprqkz, sprdpz sprdpz) {
      if (!sprqkz.spr_u2509_.containsKey(spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("iL>~*`/t(r2f4v5<)a/t/}h`/t5"))) {
         spryfz a = new spryfz(sprkyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u00148&,8),.*4>2.3d/9),)%n8),3"));
         a.spr_u201C_ = "application/vnd.openxmlformats-package.digital-signature-origin";
         sprqkz.spr_u2586__u2591_/* $VF was: spr▆░ */(a);
         byte[] abyte = new byte[0];
         boolean flag = true;
         a.spr_u2026_ = abyte;
         sprdpz.spr_u251B__u2591_/* $VF was: spr┛░ */(a.spr_u2018_, spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("iL>~*`/t(r2f4v5<)a/t/}h`/t5"));
         sprqkz.spr_u257B__u2591_/* $VF was: spr╻░ */(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */("/"))
            .spr_u2020_
            .spr_u2533__u2444_/* $VF was: spr┳⑄ */("http://schemas.openxmlformats.org/package/2006/relationships/digital-signature/origin", a.spr_u2018_);
      }
   }

   public sprtca spr_u257B__u2157_/* $VF was: spr╻⅗ */() {
      return new sprtlca(this.spr_u2031_);
   }

   @Override
   public spruca spr_u2120__u00B6_/* $VF was: spr℠¶ */(X509Certificate x509certificate, PrivateKey privatekey, String s, Date date) {
      sprppca sprppca = new sprppca(x509certificate, privatekey, s, date);
      this.spr_u2122__u2157_/* $VF was: spr™⅗ */(sprppca);
      return sprppca;
   }

   public void spr_u2122__u2157_/* $VF was: spr™⅗ */(sprppca sprppca) {
      this.spr_u2031_.add(sprppca);
   }

   public void spr_u322C__u20DD__u2157_/* $VF was: spr㈬⃝⅗ */(sprqkz sprqkz, sprdpz sprdpz) {
      spryfz spryfz = sprqkz.spr_u257B__u2591_/* $VF was: spr╻░ */(sprkyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u00148&,8),.*4>2.3d/9),)%n8),3"));
      String s = spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("z,>~*30v4`/|(.d\"h#d3#}%|\"z(t{1\u0013G\u0000>~1f`2r(w'\u007f)}#.dj#`d,x");

      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = a) {
         sprppca ax = (sprppca)this.spr_u2031_.get(a);
         ax.spr_u201C__u2158_/* $VF was: spr“⅘ */(sprqkz, a + 1, sprdpz);
         sprdpz.spr_u251B__u2591_/* $VF was: spr┛░ */(
            ax.spr_u00B6_.spr_u2018_,
            new StringBuilder()
               .insert(0, sprkyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u00148&,8),.*4>2.3d3\"'"))
               .append(a + 1)
               .append(spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("=>~*"))
               .toString()
         );
         StringBuilder stringbuilder = new StringBuilder().insert(0, s);
         String s1 = sprkyz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "w\u0012.,*4\"/%3#);3k8&,%3vb#4?0qod3((.-*3e/;%%8&,-/9-*48n$2,o;!(+*'.oyp{vd2.,*4\"/%3#);3i~w\u0012.,*4\"/%3#);`\u0002$vb9\t/qi`\u001f9;%vb#4?0qod3((.-*3e/;%%8&,-/9-*48n$2,o;!(+*'.oyp{vd2.,*4\"/%3#);3d$\"'\"4*,f3\"'%!?59%d3\"'%!?59%i`\u001f!9'.4vb0p6bd~"
         );
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = ax.spr_u00B6_.spr_u2018_;
         s1 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
         a++;
         s = stringbuilder.append(s1).toString();
      }

      s = new StringBuilder().insert(0, s).append(spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("/iA#\u007f'g/|(`.z6`x")).toString();
      spryfz spryfzx;
      spryfz spryfzxx = spryfzx = new spryfz(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(spryfz.spr_u2018_));
      spryfzx.spr_u201C_ = "application/vnd.openxmlformats-package.relationships+xml";
      sprqkz.spr_u2586__u2591_/* $VF was: spr▆░ */(spryfzx);
      spryfzx.spr_u00B6_ = new sprkez(sprqkz);
      (spryfzxx.spr_u00B6_.spr_u00AE_ = spryfzx).spr_u00B6_.spr_u252A__u253B_/* $VF was: spr┪┻ */(s);
      spryfzxx.spr_u00B6_.spr_u224B__u253B_/* $VF was: spr≋┻ */(spryfzx.spr_u00B6_.spr_u2449__u253B_/* $VF was: spr⑉┻ */());
      byte[] abyte = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s);
      sprpdja sprpdja = new sprpdja(abyte);
      sprniga ax = new sprniga(sprpdja);
      spryfzxx.spr_u2020_ = new sprpcz();
      spryfzxx.spr_u2020_.spr_u2579__u2590_/* $VF was: spr╹▐ */(ax, "");
      sprdpz.spr_u251B__u2591_/* $VF was: spr┛░ */(spryfzx.spr_u2018_, sprkyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u001f3-'3\"'%!?59%8o\u00142.,8o$2\"'\".e3\"'8n9%'3"));
   }
}
