package com.spire.presentation;

public enum TableBorderType {
   None(1),
   All(2),
   Inside(4),
   Outside(8),
   Toggle_Top(16),
   Toggle_Bottom(32),
   Toggle_Left(64),
   Toggle_Right(128),
   Inside_Horizontal(256),
   Inside_Vertical(512),
   Diagonal_Down(1024),
   Diagonal_Up(2048);

   private int spr_u201D_;

   public int getValue() {
      return this.spr_u201D_;
   }

   static {
      TableBorderType[] atablebordertype = new TableBorderType[12];
      boolean flag = true;
      atablebordertype[0] = None;
      atablebordertype[1] = All;
      atablebordertype[2] = Inside;
      atablebordertype[3] = Outside;
      atablebordertype[4] = Toggle_Top;
      atablebordertype[5] = Toggle_Bottom;
      atablebordertype[6] = Toggle_Left;
      atablebordertype[7] = Toggle_Right;
      atablebordertype[8] = Inside_Horizontal;
      atablebordertype[9] = Inside_Vertical;
      atablebordertype[10] = Diagonal_Down;
      atablebordertype[11] = Diagonal_Up;
   }

   private TableBorderType(int value) {
      this.spr_u201D_ = value;
   }
}
