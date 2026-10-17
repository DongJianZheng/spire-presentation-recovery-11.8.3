package com.spire.presentation.packages;

import java.util.Locale;
import javax.imageio.ImageWriteParam;

public class sproofa extends ImageWriteParam {
   public sproofa(Locale locale) {
      super(locale);
      this.canWriteCompressed = true;
      this.compressionMode = 1;
      this.compressionType = sproufa.spr_u224B_[0];
   }

   public sproofa() {
      this(null);
   }
}
