package com.spire.presentation.packages;

public final class sprxaq implements sprvaa {
   private final sprjjq spr_u2031_;

   @Override
   public <T> sprhfq<T> spr_u2327__u00AE_/* $VF was: spr⌧® */(sprxdq sprxdq, sprwiq<T> sprwiq) {
      sprbia sprbia;
      return (sprhfq<T>)((sprbia = sprwiq.spr_u253B__u2530_/* $VF was: spr┻┰ */().getAnnotation(sprbia.class)) == null
         ? null
         : this.spr_u258D__u2532_/* $VF was: spr▍┲ */(this.spr_u2031_, sprxdq, sprwiq, sprbia));
   }

   public sprxaq(sprjjq sprjjq) {
      this.spr_u2031_ = sprjjq;
   }

   public sprhfq<?> spr_u258D__u2532_/* $VF was: spr▍┲ */(sprjjq sprjjq, sprxdq sprxdq, sprwiq<?> sprwiq, sprbia sprbia) {
      Object object;
      sprhfq sprhfqx;
      sprhfq sprhfq;
      if ((object = sprjjq.spr_u252E__u2532_/* $VF was: spr┮┲ */(sprwiq.spr_u2506__u2530_/* $VF was: spr┆┰ */(sprbia.spr_u2522__u00AE_/* $VF was: spr┢® */())).spr_u2523__u00AE_/* $VF was: spr┣® */()) instanceof sprhfq
         )
       {
         sprhfq = sprhfqx = (sprhfq)object;
      } else if (object instanceof sprvaa) {
         sprhfq = sprhfqx = ((sprvaa)object).spr_u2327__u00AE_/* $VF was: spr⌧® */(sprxdq, sprwiq);
      } else {
         if (!(object instanceof sprpja) && !(object instanceof sprnja)) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprlui.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0016\u0002)\r3\u0005;L>\u0018+\t2\u001c+L+\u0003\u007f\u000e6\u0002;L>\u0002\u007f\u00051\u001f+\r1\u000f:L0\n\u007f"
                     )
                  )
                  .append(object.getClass().getName())
                  .append(sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("gN4\u000f&\u000f\u0007e4@)n#N7[\"]gI(]g"))
                  .append(sprwiq.toString())
                  .append(
                     sprlui.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "qL\u001f&,\u00031-;\r/\u0018:\u001e\u007f\u001a>\u0000*\t\u007f\u0001*\u001f+L=\t\u007f\r\u007f8&\u001c:-;\r/\u0018:\u001esL\u000b\u0015/\t\u001e\b>\u001c+\t-*>\u000f+\u0003-\u0015s"
                     )
                  )
                  .append(sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\r\\(A\u0014J5F&C.U\"]g@5\u000f\r\\(A\u0003J4J5F&C.U\"]i"))
                  .toString()
            );
         }

         sprpja sprpja = object instanceof sprpja ? (sprpja)object : null;
         sprnja sprnja = object instanceof sprnja ? (sprnja)object : null;
         sprhfq = sprhfqx = new sprmhq(sprpja, sprnja, sprxdq, sprwiq, null);
      }

      if (sprhfq != null && sprbia.spr_u252E__u00AE_/* $VF was: spr┮® */()) {
         sprhfqx = sprhfqx.spr_u252E__u00AE_/* $VF was: spr┮® */();
      }

      return sprhfqx;
   }
}
