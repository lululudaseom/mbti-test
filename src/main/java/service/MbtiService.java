package service;

import model.MbtiRequest;

public class MbtiService {

    public static String calculate(MbtiRequest r) {

        int E = r.e1 + r.e2 + r.e3;
        int I = (5 - r.e1) + r.i2 + (5 - r.e3);

        int N = r.n1 + r.n2 + r.n3;
        int S = (5 - r.n1) + (5 - r.n2) + (5 - r.n3);

        int F = r.f1 + r.f2 + r.f3;
        int T = (5 - r.f1) + (5 - r.f2) + (5 - r.f3);

        int J = r.j1 + r.j2 + (5 - r.p3);
        int P = (5 - r.j1) + (5 - r.j2) + r.p3;

        String e = E >= I ? "E" : "I";
        String n = N >= S ? "N" : "S";
        String f = F >= T ? "F" : "T";
        String j = J >= P ? "J" : "P";

        return e + n + f + j;
    }
}
