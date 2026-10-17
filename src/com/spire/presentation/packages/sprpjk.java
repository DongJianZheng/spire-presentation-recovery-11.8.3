package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class sprpjk implements sprlx {
   // $VF: synthetic field
   public final sprjkg spr_u203C_;
   // $VF: synthetic field
   public final sprcf spr_u201D_;
   // $VF: synthetic field
   public final sprpmk spr_u2031_;

   public sprvnk spr_u2532__u2013_/* $VF was: spr┲– */(sprhp arg0, sprvnk arg1) throws IOException {
      if (arg0 instanceof sprls && ((sprls)arg0).spr_u2529__u2013_/* $VF was: spr┩– */()) {
         sprjkg var3 = new sprjkg(this.spr_u203C_);
         ByteArrayOutputStream var4 = new ByteArrayOutputStream();
         byte[] var5 = ((sprls)arg0).spr_u2550__u2013_/* $VF was: spr═– */();
         var3.spr_u21C6__u2326_/* $VF was: spr⇆⌦ */(sprdl.spr_u222F_, new sprldn(sprtue.spr_u251D__u2021_/* $VF was: spr┝‡ */(var5)));
         var4.write(sprpmk.spr_u2538__u2446_/* $VF was: spr┸⑆ */(this.spr_u2031_, var3.spr_u215A__u2328_/* $VF was: spr⅚⌨ */(this.spr_u201D_).spr_u2018_/* $VF was: spr‘ */()).getBytes());
         var4.flush();
         sprmnk var6;
         (var6 = new sprmnk(arg1).spr_u2513__u2444_/* $VF was: spr┓⑄ */(var4.toByteArray()))
            .spr_u2327__u2446_/* $VF was: spr⌧⑆ */("Content-Type", sprxun.spr_u2156__u201C_/* $VF was: spr⅖“ */("A/P3I<A+I0NpP4C,\u0011o"));
         var6.spr_u2327__u2446_/* $VF was: spr⌧⑆ */("Content-Transfer-Encoding", "base64");
         var6.spr_u2327__u2446_/* $VF was: spr⌧⑆ */(sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("~|SgX}I>qvStI{"), Long.toString(var4.size()));
         return var6.spr_u2535__u2013_/* $VF was: spr┵– */();
      } else {
         throw new IOException(sprxun.spr_u2156__u201C_/* $VF was: spr⅖“ */("s0U-C:\u0000;O:S\u007fN0T\u007fS*P/L&\u0000\u000bl\f\u0000*N6Q*Eq"));
      }
   }

   public sprpjk(sprpmk arg0, sprjkg arg1, sprcf arg2) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u201D_ = arg2;
   }
}
