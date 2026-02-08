package com.dshades.services.impl;

import com.dshades.services.api.DataReceiverService;

import com.dshades.services.common.dto.FeedAcknowledgement;
import com.dshades.services.api.DataIngestionManager;

import com.dshades.services.exceptions.ServiceException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.core.HttpHeaders;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import static java.lang.String.format;

import org.springframework.beans.factory.annotation.Autowired;

//@Service("dataReceiverService")
//@Component("dataIngestionServiceV3")
@Service
public class DataReceiverServiceImpl implements DataReceiverService {
    @Autowired
    DataIngestionManager dataIngestionManager;

    private static final Logger LOG = LoggerFactory.getLogger(DataReceiverServiceImpl.class);


    @Override
    public FeedAcknowledgement uploadFeedAsAttachment(List<Attachment> attachments, HttpHeaders httpHeaders, HttpServletRequest request, String partnerId) throws ServiceException {
        //return "uploaded successfully for partnerId: " + partnerId + " with " + attachments.size() + " attachments.";
        ///return uploadFeed(attachments, httpHeaders, request, partnerId, sellerId, batchId, feedType, orgId, martId, tenantId, vendorId, shipNode, uploadedBy, null, null);

        return uploadFeed(attachments, httpHeaders, request, partnerId, null, null, null, null, null, null, null, null, null,null );
    }

    /*@Override
    public Greeting sayReceiver(String name) {

        return new Greeting("Welcome, " + name + "! This is from Apache CXF.");
    }*/
    /*private FeedAcknowledgement uploadFeed(List<Attachment> attachments,
                                           HttpHeaders httpHeaders,
                                           HttpServletRequest request,
                                           String partnerId,
                                           String sellerId,
                                           String batchId,
                                           String feedType,
                                           String orgId,
                                           String martId,
                                           String tenantId,
                                           String vendorId,
                                           String shipNode,
                                           String uploadedBy,
                                           String requestBody,
                                           PartnerFeedResponse feedResponse ) throws ServiceException {
        // Implement the logic to process the feed and return an acknowledgment

    }*/
    private FeedAcknowledgement uploadFeed(List<Attachment> attachments,
                                           HttpHeaders httpHeaders,
                                           HttpServletRequest request,
                                           String partnerId,
                                           String sellerId,
                                           String batchId,
                                           String feedType,
                                           String orgId,
                                           String martId,
                                           String tenantId,
                                           String vendorId,
                                           String shipNode,
                                           String uploadedBy,
                                           String requestBody) throws ServiceException {
                                           //,PartnerFeedResponse feedResponse ) throws ServiceException {
        // Implement the logic to process the feed and return an acknowledgment
        LOG.debug(format("file upload starts:: partnerId: %s, sellerId: %s, batchId: %s, feedType: %s, orgId: %s, reqUrl: %s, feedType: %s, uploadedBy: %s, apiVersion: V3",
                partnerId, sellerId, batchId, feedType, orgId, request.getPathInfo(), feedType, uploadedBy));

       /* if(enableHeaderLogging)
            LOG.info(format("Request headers : %s",httpHeaders.getRequestHeaders()));

        long startTime = System.currentTimeMillis();
        String corrId = request.getHeader(SIMULATOR_CODE_HEADER);
        String vertical = request.getHeader(WM_VERTICAL_ID);
        if(StringUtils.isBlank(request.getHeader(SIMULATOR_CODE_HEADER))) {
            List<String> corrIds = httpHeaders.getRequestHeader(HeaderElements.CONSUMER_GUID);
            corrId = corrIds!=null && !corrIds.isEmpty() ? corrIds.get(0) : null;
        }
*/
        //.....

        FeedAcknowledgement feedAcknowledgement = dataIngestionManager.uploadFileV3_pnp(attachments, request, partnerId
                //uploadFileV3(attachments, request, partnerId
                /*, sellerId, batchId, orgId, corrId, timestamp, feedType, fileType,
                prodCreationType, channelType*/
            /*    , martId, tenantId,vendorId, messageAdditionalProperties, false, uploadedBy,vertical,
                auditHeaders, requestBody, false, null, feedRoutingDTO, flowType, feedResponse,offerType, retinaHeaders*/
        );
///        LOG.info(format("file upload ends (default-XML to IB):: partnerId: %s, sellerId: %s, batchId: %s, feedType: %s, orgId: %s, [apiResponseTime=>%d] [reqUrl=>%s] [feedType=>%s] [channelType=>%s] [apiVersion=>V3] [uploadedBy=>%s] [auditHeaderPresent=>%s]", partnerId, sellerId, batchId, feedType, orgId, (System.currentTimeMillis()-startTime), request.getPathInfo(), feedType, channelType, uploadedBy,CommonAuditUtil.isAuditHeaderPresent(auditHeaders)));
        LOG.info(format("file upload ends "));
        return feedAcknowledgement;

    }
    ///
   /* public static class FeedAcknowledgement {
        private String status;
        private String message;

        public FeedAcknowledgement(String status, String message) {
            this.status = status;
            this.message = message;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }*/
}
