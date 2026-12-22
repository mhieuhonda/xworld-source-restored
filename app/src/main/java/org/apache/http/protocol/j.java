package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolException;
import org.apache.http.ProtocolVersion;

/* JADX INFO: loaded from: classes7.dex */
public class j {
    public static final int DEFAULT_WAIT_FOR_CONTINUE = 3000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34951a;

    public j(int i10) {
        this.f34951a = jf.a.positive(i10, "Wait for continue time");
    }

    public static void a(org.apache.http.h hVar) {
        try {
            hVar.close();
        } catch (IOException unused) {
        }
    }

    public boolean canResponseHaveBody(org.apache.http.o oVar, org.apache.http.q qVar) {
        int statusCode;
        return ("HEAD".equalsIgnoreCase(oVar.getRequestLine().getMethod()) || (statusCode = qVar.getStatusLine().getStatusCode()) < 200 || statusCode == 204 || statusCode == 304 || statusCode == 205) ? false : true;
    }

    public org.apache.http.q doReceiveResponse(org.apache.http.o oVar, org.apache.http.h hVar, f fVar) throws HttpException, IOException {
        jf.a.notNull(oVar, "HTTP request");
        jf.a.notNull(hVar, "Client connection");
        jf.a.notNull(fVar, "HTTP context");
        org.apache.http.q qVarReceiveResponseHeader = null;
        int statusCode = 0;
        while (true) {
            if (qVarReceiveResponseHeader != null && statusCode >= 200) {
                return qVarReceiveResponseHeader;
            }
            qVarReceiveResponseHeader = hVar.receiveResponseHeader();
            statusCode = qVarReceiveResponseHeader.getStatusLine().getStatusCode();
            if (statusCode < 100) {
                throw new ProtocolException("Invalid response: " + qVarReceiveResponseHeader.getStatusLine());
            }
            if (canResponseHaveBody(oVar, qVarReceiveResponseHeader)) {
                hVar.receiveResponseEntity(qVarReceiveResponseHeader);
            }
        }
    }

    public org.apache.http.q doSendRequest(org.apache.http.o oVar, org.apache.http.h hVar, f fVar) throws HttpException, IOException {
        jf.a.notNull(oVar, "HTTP request");
        jf.a.notNull(hVar, "Client connection");
        jf.a.notNull(fVar, "HTTP context");
        fVar.setAttribute(g.HTTP_CONNECTION, hVar);
        fVar.setAttribute(g.HTTP_REQ_SENT, Boolean.FALSE);
        hVar.sendRequestHeader(oVar);
        org.apache.http.q qVar = null;
        if (oVar instanceof org.apache.http.l) {
            ProtocolVersion protocolVersion = oVar.getRequestLine().getProtocolVersion();
            org.apache.http.l lVar = (org.apache.http.l) oVar;
            boolean z10 = true;
            if (lVar.expectContinue() && !protocolVersion.lessEquals(HttpVersion.HTTP_1_0)) {
                hVar.flush();
                if (hVar.isResponseAvailable(this.f34951a)) {
                    org.apache.http.q qVarReceiveResponseHeader = hVar.receiveResponseHeader();
                    if (canResponseHaveBody(oVar, qVarReceiveResponseHeader)) {
                        hVar.receiveResponseEntity(qVarReceiveResponseHeader);
                    }
                    int statusCode = qVarReceiveResponseHeader.getStatusLine().getStatusCode();
                    if (statusCode >= 200) {
                        z10 = false;
                        qVar = qVarReceiveResponseHeader;
                    } else if (statusCode != 100) {
                        throw new ProtocolException("Unexpected response: " + qVarReceiveResponseHeader.getStatusLine());
                    }
                }
            }
            if (z10) {
                hVar.sendRequestEntity(lVar);
            }
        }
        hVar.flush();
        fVar.setAttribute(g.HTTP_REQ_SENT, Boolean.TRUE);
        return qVar;
    }

    public org.apache.http.q execute(org.apache.http.o oVar, org.apache.http.h hVar, f fVar) throws HttpException, IOException {
        jf.a.notNull(oVar, "HTTP request");
        jf.a.notNull(hVar, "Client connection");
        jf.a.notNull(fVar, "HTTP context");
        try {
            org.apache.http.q qVarDoSendRequest = doSendRequest(oVar, hVar, fVar);
            return qVarDoSendRequest == null ? doReceiveResponse(oVar, hVar, fVar) : qVarDoSendRequest;
        } catch (IOException e10) {
            a(hVar);
            throw e10;
        } catch (RuntimeException e11) {
            a(hVar);
            throw e11;
        } catch (HttpException e12) {
            a(hVar);
            throw e12;
        }
    }

    public void postProcess(org.apache.http.q qVar, h hVar, f fVar) throws HttpException, IOException {
        jf.a.notNull(qVar, "HTTP response");
        jf.a.notNull(hVar, "HTTP processor");
        jf.a.notNull(fVar, "HTTP context");
        fVar.setAttribute(g.HTTP_RESPONSE, qVar);
        hVar.process(qVar, fVar);
    }

    public void preProcess(org.apache.http.o oVar, h hVar, f fVar) throws HttpException, IOException {
        jf.a.notNull(oVar, "HTTP request");
        jf.a.notNull(hVar, "HTTP processor");
        jf.a.notNull(fVar, "HTTP context");
        fVar.setAttribute(g.HTTP_REQUEST, oVar);
        hVar.process(oVar, fVar);
    }

    public j() {
        this(3000);
    }
}
