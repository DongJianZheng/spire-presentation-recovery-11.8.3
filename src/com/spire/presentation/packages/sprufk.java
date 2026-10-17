package com.spire.presentation.packages;

public class sprufk implements sprry {
   private final spraq spr_u2026_;
   private final byte[] spr_u203C_;
   private final int spr_u201D_;
   private final byte[] spr_u2031_;

   public sprufk(spraq spraq, byte[] abyte, byte[] abyte1, int i) {
      this.spr_u2026_ = spraq;
      this.spr_u203C_ = abyte;
      this.spr_u2031_ = abyte1;
      this.spr_u201D_ = i;
   }

   @Override
   public sprdv spr_u2019__u00AC_/* $VF was: spr’¬ */(sprwj sprwj) {
      return new sprxmk(this.spr_u2026_, this.spr_u201D_, sprwj, this.spr_u2031_, this.spr_u203C_);
   }

   @Override
   public String spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u2026_ instanceof sprfwk
         ? new StringBuilder()
            .insert(0, sprpcr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f|\u0016rzu\u0005s\u0010\u001c"))
            .append(sprnpk.spr_u2531__u2444_/* $VF was: spr┱⑄ */(((sprfwk)this.spr_u2026_).spr_u253E__uFE3B_/* $VF was: spr┾︻ */()))
            .toString()
         : new StringBuilder().insert(0, sprhql.spr_u2156__u201C_/* $VF was: spr⅖“ */("MjDd(cWeB\n")).append(this.spr_u2026_.spr_u2589_/* $VF was: spr▉ */()).toString();
   }
}
