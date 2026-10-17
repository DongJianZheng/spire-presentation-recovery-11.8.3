package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class sprckda extends sprkxca {
   public static HashMap<Integer, Integer> spr_u201D_ = new HashMap<>();
   public static HashMap<Integer, Integer> spr_u2031_ = new HashMap<>();

   public sprckda() {
      super(20420);
   }

   @Override
   public char spr_u252E__u215B_/* $VF was: spr┮⅛ */(byte i) {
      return (char)spr_u201D_.get(i & 0xFF).intValue();
   }

   @Override
   public byte spr_u2444__u215C_/* $VF was: spr⑄⅜ */(char i) {
      if (spr_u2031_.containsKey(i)) {
         return spr_u2031_.get(i).byteValue();
      }

      short short104;
      switch (i) {
         case 1569:
            short104 = 70;


            int b66 = 70;
            break;
         case 1570:
            byte b65;
            short104 = b65 = 71;
            break;
         case 1571:
            byte b64;
            short104 = b64 = 73;
            break;
         case 1572:
            byte b63;
            short104 = b63 = 82;
            break;
         case 1574:
            byte b62;
            short104 = b62 = 85;
            break;
         case 1575:
            byte b61;
            short104 = b61 = 86;
            break;
         case 1576:
            byte b60;
            short104 = b60 = 88;
            break;
         case 1577:
            byte b59;
            short104 = b59 = 98;
            break;
         case 1578:
            byte b58;
            short104 = b58 = 99;
            break;
         case 1579:
            byte b57;
            short104 = b57 = 101;
            break;
         case 1580:
            byte b56;
            short104 = b56 = 103;
            break;
         case 1581:
            byte b55;
            short104 = b55 = 105;
            break;
         case 1582:
            byte b54;
            short104 = b54 = 113;
            break;
         case 1583:
            byte b53;
            short104 = b53 = 115;
            break;
         case 1584:
            byte b52;
            short104 = b52 = 116;
            break;
         case 1585:
            byte b51;
            short104 = b51 = 117;
            break;
         case 1586:
            byte b50;
            short104 = b50 = 118;
            break;
         case 1587:
            byte b49;
            short104 = b49 = 119;
            break;
         case 1588:
            short short103;
            short104 = short103 = 128;
            break;
         case 1589:
            short short102;
            short104 = short102 = 139;
            break;
         case 1590:
            short short101;
            short104 = short101 = 141;
            break;
         case 1591:
            short short100;
            short104 = short100 = 143;
            break;
         case 1592:
            short short99;
            short104 = short99 = 144;
            break;
         case 1593:
            short short98;
            short104 = short98 = 154;
            break;
         case 1594:
            short short97;
            short104 = short97 = 158;
            break;
         case 1601:
            short short96;
            short104 = short96 = 171;
            break;
         case 1602:
            short short95;
            short104 = short95 = 173;
            break;
         case 1603:
            short short94;
            short104 = short94 = 175;
            break;
         case 1604:
            short short93;
            short104 = short93 = 177;
            break;
         case 1605:
            short short92;
            short104 = short92 = 187;
            break;
         case 1606:
            short short91;
            short104 = short91 = 189;
            break;
         case 1607:
            short short90;
            short104 = short90 = 191;
            break;
         case 1608:
            short short89;
            short104 = short89 = 207;
            break;
         case 1609:
            short short88;
            short104 = short88 = 218;
            break;
         case 1610:
            short short87;
            short104 = short87 = 220;
            break;
         case 1617:
            byte b48;
            short104 = b48 = 66;
            break;
         case 1642:
            byte b47;
            short104 = b47 = 108;
            break;
         case 1643:
            byte b46;
            short104 = b46 = 107;
            break;
         case 1644:
            byte b45;
            short104 = b45 = 75;
            break;
         case 1645:
            byte b44;
            short104 = b44 = 92;
            break;
         case 65158:
            byte b43;
            short104 = b43 = 82;
            break;
         case 65164:
            byte b42;
            short104 = b42 = 85;
            break;
         case 65168:
            byte b41;
            short104 = b41 = 88;
            break;
         case 65170:
            byte b40;
            short104 = b40 = 89;
            break;
         case 65172:
            byte b39;
            short104 = b39 = 98;
            break;
         case 65174:
            byte b38;
            short104 = b38 = 99;
            break;
         case 65176:
            byte b37;
            short104 = b37 = 100;
            break;
         case 65178:
            byte b36;
            short104 = b36 = 101;
            break;
         case 65180:
            byte b35;
            short104 = b35 = 102;
            break;
         case 65182:
            byte b34;
            short104 = b34 = 103;
            break;
         case 65184:
            byte b33;
            short104 = b33 = 104;
            break;
         case 65186:
            byte b32;
            short104 = b32 = 105;
            break;
         case 65188:
            byte b31;
            short104 = b31 = 112;
            break;
         case 65190:
            byte b30;
            short104 = b30 = 113;
            break;
         case 65192:
            byte b29;
            short104 = b29 = 114;
            break;
         case 65194:
            byte b28;
            short104 = b28 = 115;
            break;
         case 65196:
            byte b27;
            short104 = b27 = 116;
            break;
         case 65198:
            byte b26;
            short104 = b26 = 117;
            break;
         case 65200:
            byte b25;
            short104 = b25 = 118;
            break;
         case 65204:
            byte b24;
            short104 = b24 = 120;
            break;
         case 65208:
            short short86;
            short104 = short86 = 138;
            break;
         case 65212:
            short short85;
            short104 = short85 = 140;
            break;
         case 65216:
            short short84;
            short104 = short84 = 142;
            break;
         case 65217:
            short short83;
            short104 = short83 = 143;
            break;
         case 65218:
            short short82;
            short104 = short82 = 143;
            break;
         case 65220:
            short short81;
            short104 = short81 = 143;
            break;
         case 65221:
            short short80;
            short104 = short80 = 144;
            break;
         case 65222:
            short short79;
            short104 = short79 = 144;
            break;
         case 65224:
            short short78;
            short104 = short78 = 144;
            break;
         case 65234:
            short short77;
            short104 = short77 = 171;
            break;
         case 65236:
            short short76;
            short104 = short76 = 172;
            break;
         case 65238:
            short short75;
            short104 = short75 = 173;
            break;
         case 65240:
            short short74;
            short104 = short74 = 174;
            break;
         case 65242:
            short short73;
            short104 = short73 = 175;
            break;
         case 65244:
            short short72;
            short104 = short72 = 176;
            break;
         case 65246:
            short short71;
            short104 = short71 = 177;
            break;
         case 65248:
            short short70;
            short104 = short70 = 186;
            break;
         case 65250:
            short short69;
            short104 = short69 = 187;
            break;
         case 65252:
            short short68;
            short104 = short68 = 188;
            break;
         case 65254:
            short short67;
            short104 = short67 = 189;
            break;
         case 65256:
            short short66;
            short104 = short66 = 190;
            break;
         case 65258:
            short short65;
            short104 = short65 = 191;
            break;
         case 65262:
            short short64;
            short104 = short64 = 207;
            break;
         case 65268:
            short short63;
            short104 = short63 = 222;
            break;
         case 65281:
            byte b23;
            short104 = b23 = 90;
            break;
         case 65282:
            byte b22;
            short104 = b22 = 127;
            break;
         case 65283:
            byte b21;
            short104 = b21 = 123;
            break;
         case 65284:
            byte b20;
            short104 = b20 = 91;
            break;
         case 65285:
            byte b19;
            short104 = b19 = 108;
            break;
         case 65286:
            byte b18;
            short104 = b18 = 80;
            break;
         case 65287:
            byte b17;
            short104 = b17 = 125;
            break;
         case 65288:
            byte b16;
            short104 = b16 = 77;
            break;
         case 65289:
            byte b15;
            short104 = b15 = 93;
            break;
         case 65290:
            byte b14;
            short104 = b14 = 92;
            break;
         case 65291:
            byte b13;
            short104 = b13 = 78;
            break;
         case 65292:
            byte b12;
            short104 = b12 = 107;
            break;
         case 65293:
            byte b11;
            short104 = b11 = 96;
            break;
         case 65294:
            byte b10;
            short104 = b10 = 75;
            break;
         case 65295:
            byte b9;
            short104 = b9 = 97;
            break;
         case 65296:
            short short62;
            short104 = short62 = 240;
            break;
         case 65297:
            short short61;
            short104 = short61 = 241;
            break;
         case 65298:
            short short60;
            short104 = short60 = 242;
            break;
         case 65299:
            short short59;
            short104 = short59 = 243;
            break;
         case 65300:
            short short58;
            short104 = short58 = 244;
            break;
         case 65301:
            short short57;
            short104 = short57 = 245;
            break;
         case 65302:
            short short56;
            short104 = short56 = 246;
            break;
         case 65303:
            short short55;
            short104 = short55 = 247;
            break;
         case 65304:
            short short54;
            short104 = short54 = 248;
            break;
         case 65305:
            short short53;
            short104 = short53 = 249;
            break;
         case 65306:
            byte b8;
            short104 = b8 = 122;
            break;
         case 65307:
            byte b7;
            short104 = b7 = 94;
            break;
         case 65308:
            byte b6;
            short104 = b6 = 76;
            break;
         case 65309:
            byte b5;
            short104 = b5 = 126;
            break;
         case 65310:
            byte b4;
            short104 = b4 = 110;
            break;
         case 65312:
            byte b3;
            short104 = b3 = 124;
            break;
         case 65313:
            short short52;
            short104 = short52 = 193;
            break;
         case 65314:
            short short51;
            short104 = short51 = 194;
            break;
         case 65315:
            short short50;
            short104 = short50 = 195;
            break;
         case 65316:
            short short49;
            short104 = short49 = 196;
            break;
         case 65317:
            short short48;
            short104 = short48 = 197;
            break;
         case 65318:
            short short47;
            short104 = short47 = 198;
            break;
         case 65319:
            short short46;
            short104 = short46 = 199;
            break;
         case 65320:
            short short45;
            short104 = short45 = 200;
            break;
         case 65321:
            short short44;
            short104 = short44 = 201;
            break;
         case 65322:
            short short43;
            short104 = short43 = 209;
            break;
         case 65323:
            short short42;
            short104 = short42 = 210;
            break;
         case 65324:
            short short41;
            short104 = short41 = 211;
            break;
         case 65325:
            short short40;
            short104 = short40 = 212;
            break;
         case 65326:
            short short39;
            short104 = short39 = 213;
            break;
         case 65327:
            short short38;
            short104 = short38 = 214;
            break;
         case 65328:
            short short37;
            short104 = short37 = 215;
            break;
         case 65329:
            short short36;
            short104 = short36 = 216;
            break;
         case 65330:
            short short35;
            short104 = short35 = 217;
            break;
         case 65331:
            short short34;
            short104 = short34 = 226;
            break;
         case 65332:
            short short33;
            short104 = short33 = 227;
            break;
         case 65333:
            short short32;
            short104 = short32 = 228;
            break;
         case 65334:
            short short31;
            short104 = short31 = 229;
            break;
         case 65335:
            short short30;
            short104 = short30 = 230;
            break;
         case 65336:
            short short29;
            short104 = short29 = 231;
            break;
         case 65337:
            short short28;
            short104 = short28 = 232;
            break;
         case 65338:
            short short27;
            short104 = short27 = 233;
            break;
         case 65343:
            byte b2;
            short104 = b2 = 109;
            break;
         case 65345:
            short short26;
            short104 = short26 = 129;
            break;
         case 65346:
            short short25;
            short104 = short25 = 130;
            break;
         case 65347:
            short short24;
            short104 = short24 = 131;
            break;
         case 65348:
            short short23;
            short104 = short23 = 132;
            break;
         case 65349:
            short short22;
            short104 = short22 = 133;
            break;
         case 65350:
            short short21;
            short104 = short21 = 134;
            break;
         case 65351:
            short short20;
            short104 = short20 = 135;
            break;
         case 65352:
            short short19;
            short104 = short19 = 136;
            break;
         case 65353:
            short short18;
            short104 = short18 = 137;
            break;
         case 65354:
            short short17;
            short104 = short17 = 145;
            break;
         case 65355:
            short short16;
            short104 = short16 = 146;
            break;
         case 65356:
            short short15;
            short104 = short15 = 147;
            break;
         case 65357:
            short short14;
            short104 = short14 = 148;
            break;
         case 65358:
            short short13;
            short104 = short13 = 149;
            break;
         case 65359:
            short short12;
            short104 = short12 = 150;
            break;
         case 65360:
            short short11;
            short104 = short11 = 151;
            break;
         case 65361:
            short short10;
            short104 = short10 = 152;
            break;
         case 65362:
            short short9;
            short104 = short9 = 153;
            break;
         case 65363:
            short short8;
            short104 = short8 = 162;
            break;
         case 65364:
            short short7;
            short104 = short7 = 163;
            break;
         case 65365:
            short short6;
            short104 = short6 = 164;
            break;
         case 65366:
            short short5;
            short104 = short5 = 165;
            break;
         case 65367:
            short short4;
            short104 = short4 = 166;
            break;
         case 65368:
            short short3;
            short104 = short3 = 167;
            break;
         case 65369:
            short short2;
            short104 = short2 = 168;
            break;
         case 65370:
            short short1;
            short104 = short1 = 169;
            break;
         case 65372:
            byte b1;
            short104 = b1 = 79;
            break;
         default:
            byte b0;
            short104 = b0 = 111;
      }

      return (byte)short104;
   }

   static {
      spr_u201D_.put(0, 0);
      spr_u201D_.put(1, 1);
      spr_u201D_.put(2, 2);
      spr_u201D_.put(3, 3);
      spr_u201D_.put(4, 156);
      spr_u201D_.put(5, 9);
      spr_u201D_.put(6, 134);
      spr_u201D_.put(7, 127);
      spr_u201D_.put(8, 151);
      spr_u201D_.put(9, 141);
      spr_u201D_.put(10, 142);
      spr_u201D_.put(11, 11);
      spr_u201D_.put(12, 12);
      spr_u201D_.put(13, 13);
      spr_u201D_.put(14, 14);
      spr_u201D_.put(15, 15);
      spr_u201D_.put(16, 16);
      spr_u201D_.put(17, 17);
      spr_u201D_.put(18, 18);
      spr_u201D_.put(19, 19);
      spr_u201D_.put(20, 157);
      spr_u201D_.put(21, 133);
      spr_u201D_.put(22, 8);
      spr_u201D_.put(23, 135);
      spr_u201D_.put(24, 24);
      spr_u201D_.put(25, 25);
      spr_u201D_.put(26, 146);
      spr_u201D_.put(27, 143);
      spr_u201D_.put(28, 28);
      spr_u201D_.put(29, 29);
      spr_u201D_.put(30, 30);
      spr_u201D_.put(31, 31);
      spr_u201D_.put(32, 128);
      spr_u201D_.put(33, 129);
      spr_u201D_.put(34, 130);
      spr_u201D_.put(35, 131);
      spr_u201D_.put(36, 132);
      spr_u201D_.put(37, 10);
      spr_u201D_.put(38, 23);
      spr_u201D_.put(39, 27);
      spr_u201D_.put(40, 136);
      spr_u201D_.put(41, 137);
      spr_u201D_.put(42, 138);
      spr_u201D_.put(43, 139);
      spr_u201D_.put(44, 140);
      spr_u201D_.put(45, 5);
      spr_u201D_.put(46, 6);
      spr_u201D_.put(47, 7);
      spr_u201D_.put(48, 144);
      spr_u201D_.put(49, 145);
      spr_u201D_.put(50, 22);
      spr_u201D_.put(51, 147);
      spr_u201D_.put(52, 148);
      spr_u201D_.put(53, 149);
      spr_u201D_.put(54, 150);
      spr_u201D_.put(55, 4);
      spr_u201D_.put(56, 152);
      spr_u201D_.put(57, 153);
      spr_u201D_.put(58, 154);
      spr_u201D_.put(59, 155);
      spr_u201D_.put(60, 20);
      spr_u201D_.put(61, 21);
      spr_u201D_.put(62, 158);
      spr_u201D_.put(63, 26);
      spr_u201D_.put(64, 32);
      spr_u201D_.put(65, 160);
      spr_u201D_.put(66, 65148);
      spr_u201D_.put(67, 65149);
      spr_u201D_.put(68, 1600);
      spr_u201D_.put(69, 63740);
      spr_u201D_.put(70, 65152);
      spr_u201D_.put(71, 65153);
      spr_u201D_.put(72, 65154);
      spr_u201D_.put(73, 65155);
      spr_u201D_.put(74, 162);
      spr_u201D_.put(75, 46);
      spr_u201D_.put(76, 60);
      spr_u201D_.put(77, 40);
      spr_u201D_.put(78, 43);
      spr_u201D_.put(79, 124);
      spr_u201D_.put(80, 38);
      spr_u201D_.put(81, 65156);
      spr_u201D_.put(82, 65157);
      spr_u201D_.put(83, 63);
      spr_u201D_.put(84, 63);
      spr_u201D_.put(85, 65163);
      spr_u201D_.put(86, 65165);
      spr_u201D_.put(87, 65166);
      spr_u201D_.put(88, 65167);
      spr_u201D_.put(89, 65169);
      spr_u201D_.put(90, 33);
      spr_u201D_.put(91, 36);
      spr_u201D_.put(92, 42);
      spr_u201D_.put(93, 41);
      spr_u201D_.put(94, 59);
      spr_u201D_.put(95, 172);
      spr_u201D_.put(96, 45);
      spr_u201D_.put(97, 47);
      spr_u201D_.put(98, 65171);
      spr_u201D_.put(99, 65173);
      spr_u201D_.put(100, 65175);
      spr_u201D_.put(101, 65177);
      spr_u201D_.put(102, 65179);
      spr_u201D_.put(103, 65181);
      spr_u201D_.put(104, 65183);
      spr_u201D_.put(105, 65185);
      spr_u201D_.put(106, 166);
      spr_u201D_.put(107, 44);
      spr_u201D_.put(108, 37);
      spr_u201D_.put(109, 95);
      spr_u201D_.put(110, 62);
      spr_u201D_.put(111, 63);
      spr_u201D_.put(112, 65187);
      spr_u201D_.put(113, 65189);
      spr_u201D_.put(114, 65191);
      spr_u201D_.put(115, 65193);
      spr_u201D_.put(116, 65195);
      spr_u201D_.put(117, 65197);
      spr_u201D_.put(118, 65199);
      spr_u201D_.put(119, 63734);
      spr_u201D_.put(120, 65203);
      spr_u201D_.put(121, 1548);
      spr_u201D_.put(122, 58);
      spr_u201D_.put(123, 35);
      spr_u201D_.put(124, 64);
      spr_u201D_.put(125, 39);
      spr_u201D_.put(126, 61);
      spr_u201D_.put(127, 34);
      spr_u201D_.put(128, 63733);
      spr_u201D_.put(129, 97);
      spr_u201D_.put(130, 98);
      spr_u201D_.put(131, 99);
      spr_u201D_.put(132, 100);
      spr_u201D_.put(133, 101);
      spr_u201D_.put(134, 102);
      spr_u201D_.put(135, 103);
      spr_u201D_.put(136, 104);
      spr_u201D_.put(137, 105);
      spr_u201D_.put(138, 65207);
      spr_u201D_.put(139, 63732);
      spr_u201D_.put(140, 65211);
      spr_u201D_.put(141, 63735);
      spr_u201D_.put(142, 65215);
      spr_u201D_.put(143, 65219);
      spr_u201D_.put(144, 65223);
      spr_u201D_.put(145, 106);
      spr_u201D_.put(146, 107);
      spr_u201D_.put(147, 108);
      spr_u201D_.put(148, 109);
      spr_u201D_.put(149, 110);
      spr_u201D_.put(150, 111);
      spr_u201D_.put(151, 112);
      spr_u201D_.put(152, 113);
      spr_u201D_.put(153, 114);
      spr_u201D_.put(154, 65225);
      spr_u201D_.put(155, 65226);
      spr_u201D_.put(156, 65227);
      spr_u201D_.put(157, 65228);
      spr_u201D_.put(158, 65229);
      spr_u201D_.put(159, 65230);
      spr_u201D_.put(160, 65231);
      spr_u201D_.put(161, 247);
      spr_u201D_.put(162, 115);
      spr_u201D_.put(163, 116);
      spr_u201D_.put(164, 117);
      spr_u201D_.put(165, 118);
      spr_u201D_.put(166, 119);
      spr_u201D_.put(167, 120);
      spr_u201D_.put(168, 121);
      spr_u201D_.put(169, 122);
      spr_u201D_.put(170, 65232);
      spr_u201D_.put(171, 65233);
      spr_u201D_.put(172, 65235);
      spr_u201D_.put(173, 65237);
      spr_u201D_.put(174, 65239);
      spr_u201D_.put(175, 65241);
      spr_u201D_.put(176, 65243);
      spr_u201D_.put(177, 65245);
      spr_u201D_.put(178, 65269);
      spr_u201D_.put(179, 65270);
      spr_u201D_.put(180, 65271);
      spr_u201D_.put(181, 65272);
      spr_u201D_.put(182, 63);
      spr_u201D_.put(183, 63);
      spr_u201D_.put(184, 65275);
      spr_u201D_.put(185, 65276);
      spr_u201D_.put(186, 65247);
      spr_u201D_.put(187, 65249);
      spr_u201D_.put(188, 65251);
      spr_u201D_.put(189, 65253);
      spr_u201D_.put(190, 65255);
      spr_u201D_.put(191, 65257);
      spr_u201D_.put(192, 1563);
      spr_u201D_.put(193, 65);
      spr_u201D_.put(194, 66);
      spr_u201D_.put(195, 67);
      spr_u201D_.put(196, 68);
      spr_u201D_.put(197, 69);
      spr_u201D_.put(198, 70);
      spr_u201D_.put(199, 71);
      spr_u201D_.put(200, 72);
      spr_u201D_.put(201, 73);
      spr_u201D_.put(202, 173);
      spr_u201D_.put(203, 65259);
      spr_u201D_.put(204, 63);
      spr_u201D_.put(205, 65260);
      spr_u201D_.put(206, 63);
      spr_u201D_.put(207, 65261);
      spr_u201D_.put(208, 1567);
      spr_u201D_.put(209, 74);
      spr_u201D_.put(210, 75);
      spr_u201D_.put(211, 76);
      spr_u201D_.put(212, 77);
      spr_u201D_.put(213, 78);
      spr_u201D_.put(214, 79);
      spr_u201D_.put(215, 80);
      spr_u201D_.put(216, 81);
      spr_u201D_.put(217, 82);
      spr_u201D_.put(218, 65263);
      spr_u201D_.put(219, 65264);
      spr_u201D_.put(220, 65265);
      spr_u201D_.put(221, 65266);
      spr_u201D_.put(222, 65267);
      spr_u201D_.put(223, 1632);
      spr_u201D_.put(224, 215);
      spr_u201D_.put(225, 8199);
      spr_u201D_.put(226, 83);
      spr_u201D_.put(227, 84);
      spr_u201D_.put(228, 85);
      spr_u201D_.put(229, 86);
      spr_u201D_.put(230, 87);
      spr_u201D_.put(231, 88);
      spr_u201D_.put(232, 89);
      spr_u201D_.put(233, 90);
      spr_u201D_.put(234, 1633);
      spr_u201D_.put(235, 1634);
      spr_u201D_.put(236, 63);
      spr_u201D_.put(237, 1635);
      spr_u201D_.put(238, 1636);
      spr_u201D_.put(239, 1637);
      spr_u201D_.put(240, 48);
      spr_u201D_.put(241, 49);
      spr_u201D_.put(242, 50);
      spr_u201D_.put(243, 51);
      spr_u201D_.put(244, 52);
      spr_u201D_.put(245, 53);
      spr_u201D_.put(246, 54);
      spr_u201D_.put(247, 55);
      spr_u201D_.put(248, 56);
      spr_u201D_.put(249, 57);
      spr_u201D_.put(250, 63);
      spr_u201D_.put(251, 1638);
      spr_u201D_.put(252, 1639);
      spr_u201D_.put(253, 1640);
      spr_u201D_.put(254, 1641);
      spr_u201D_.put(255, 159);
      Iterator iterator = spr_u201D_.entrySet().iterator();

      while (iterator.hasNext()) {
         Entry entry;
         if ((Integer)(entry = (Entry)iterator.next()).getValue() != 63) {
            spr_u2031_.put((Integer)entry.getValue(), (Integer)entry.getKey());
         } else {
            spr_u2031_.put(63, 111);
         }
      }
   }
}
