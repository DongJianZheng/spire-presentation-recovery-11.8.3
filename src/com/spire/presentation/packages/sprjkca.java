package com.spire.presentation.packages;

import com.spire.presentation.ICommentAuthor;
import com.spire.presentation.collections.CommentCollection;
import com.spire.presentation.drawing.ExtensionList;

public final class sprjkca implements ICommentAuthor {
   private CommentCollection spr_u2022_;
   private long spr_u00AE_;
   public ExtensionList spr_u00A9_ = new ExtensionList();
   public String spr_u2019_;
   public int spr_u00B6_;
   private String spr_u201C_;
   public String spr_u2018_;
   public boolean spr_u2020_ = false;
   public int spr_u2026_;
   public String spr_u203C_;
   private String spr_u201D_;
   public sprrbca spr_u2031_;

   public sprjkca(sprrbca sprrbca, String s, String s1, String s2, String s3, String s4) {
      this.spr_u2020_ = true;
      this.spr_u2031_ = sprrbca;
      this.spr_u2019_ = s;
      this.spr_u201C_ = s1;
      this.spr_u201D_ = s2;
      this.spr_u2018_ = s3;
      this.spr_u203C_ = s4;
      this.spr_u2022_ = new CommentCollection(this);
   }

   @Override
   public String getInitials() {
      return this.spr_u201D_;
   }

   public sprjkca(sprrbca sprrbca, long i, String s, String s1) {
      this(sprrbca, i, s, s1, 0, -1);
   }

   @Override
   public int getLastIndex() {
      return this.spr_u00B6_;
   }

   @Override
   public CommentCollection getCommentsList() {
      return this.spr_u2022_;
   }

   @Override
   public void setName(String s) {
      this.spr_u201C_ = s;
   }

   public sprjkca(sprrbca sprrbca, long i, String s, String s1, int j, int k) {
      this.spr_u2031_ = sprrbca;
      this.spr_u00AE_ = i;
      this.spr_u201C_ = s;
      this.spr_u201D_ = s1;
      this.spr_u00B6_ = j;
      this.spr_u2026_ = k;
      this.spr_u2022_ = new CommentCollection(this);
   }

   @Override
   public void setInitials(String s) {
      this.spr_u201D_ = s;
   }

   @Override
   public ExtensionList getExtensionList() {
      return this.spr_u00A9_;
   }

   @Override
   public String getName() {
      return this.spr_u201C_;
   }

   @Override
   public int getColorIndex() {
      return this.spr_u2026_;
   }

   @Override
   public long getId() {
      return this.spr_u00AE_;
   }
}
