package com.spire.presentation.packages;

import java.io.IOException;
import java.net.ProtocolException;

public final class sprhtp implements sprwda {
   private final int spr_u203C_;
   private boolean spr_u201D_;
   private final sprhrp spr_u2031_ = new sprhrp();

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return spratp.spr_u201D_;
   }

   public sprhtp(int i) {
      this.spr_u203C_ = i;
   }

   public void spr_u2516__u2536_/* $VF was: spr┖┶ */(sprwda sprwda) throws IOException {
      sprhrp sprhrp = new sprhrp();
      this.spr_u2031_.spr_u258F__u2536_/* $VF was: spr▏┶ */(sprhrp, 0L, this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */());
      sprwda.spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp, sprhrp.spr_u2339_/* $VF was: spr⌹ */());
   }

   @Override
   public void flush() throws IOException {
   }

   @Override
   public void spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp sprhrp, long i) throws IOException {
      if (this.spr_u201D_) {
         throw new IllegalStateException(sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u001di\u0002c\u0015"));
      }

      sprtpp.spr_u232D__u252B_/* $VF was: spr⌭┫ */(sprhrp.spr_u2339_/* $VF was: spr⌹ */(), 0L, i);
      if (this.spr_u203C_ != -1 && this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */() > this.spr_u203C_ - i) {
         throw new ProtocolException(
            new StringBuilder()
               .insert(0, sprvzb.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u0000n\u001dh\u001ch\u001c-\u001bb\u0016y\u001dc\f \u0014h\u0016j\feXa\u0011`\u0011yXb\u001e-"))
               .append(this.spr_u203C_)
               .append(sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u0013\u007f\u0005c\u0002"))
               .toString()
         );
      }

      this.spr_u2031_.spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp, i);
   }

   @Override
   public void close() throws IOException {
      if (!this.spr_u201D_) {
         this.spr_u201D_ = true;
         if (this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */() < this.spr_u203C_) {
            throw new ProtocolException(
               new StringBuilder()
                  .insert(0, sprvzb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bb\u0016y\u001dc\f \u0014h\u0016j\feX}\nb\u0015d\u000bh\u001c-"))
                  .append(this.spr_u203C_)
                  .append(sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("Qd\br\u0014u]&\u0013s\u0005&\u0003c\u0012c\u0018p\u0014bQ"))
                  .append(this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */())
                  .toString()
            );
         }
      }
   }

   public long spr_u2592__u2536_/* $VF was: spr▒┶ */() throws IOException {
      return this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */();
   }

   public sprhtp() {
      this(-1);
   }
}
