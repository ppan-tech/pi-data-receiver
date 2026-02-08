package com.dshades.services.impl;

import com.dshades.services.api.DataIngestionManager;
import com.dshades.services.exceptions.ServiceException;

import jakarta.activation.DataHandler;
import jakarta.servlet.http.HttpServletRequest;


import java.io.*;
import java.util.List;
import java.util.Map;

import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.slf4j.Logger;
import com.dshades.services.common.dto.FeedAcknowledgement;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Component;

@Component("dataIngestionManager")
public class DataIngestionManagerImpl implements DataIngestionManager {

    private final static Logger LOGGER = LoggerFactory.getLogger(DataIngestionManagerImpl.class);
    ///@Override
    /*public com.walmart.partnerapi.model.v30.response.FeedAcknowledgement uploadFileV3(List<Attachment> attachments, HttpServletRequest request, String partnerId, String sellerId, String batchId,
                                                                                      String orgId, String corrId, Long timestamp, String feedType, String fileType, String prodCreationType,
                                                                                      String channelType, String martId, String tenantId, String vendorId, Map<String, String> messageAdditionalProperties,
                                                                                      boolean isCanada, String uploadedBy, String vertical, Map<String, String> auditHeaders, String requestBody, String offerType, Map<String, String> retinaHeaders) throws ServiceException {
        return uploadFileV3(attachments, request, partnerId, sellerId, batchId, orgId, corrId, timestamp, feedType, fileType, prodCreationType, channelType
                ///, martId, tenantId, vendorId, messageAdditionalProperties, isCanada, uploadedBy, vertical, auditHeaders, requestBody, false, null, null, null, null, offerType, retinaHeaders
        );
    }*/

    public FeedAcknowledgement uploadFileV3(List<Attachment> attachments, HttpServletRequest request, String partnerId, String sellerId, String batchId,
                                                                                      String orgId, String corrId, Long timestamp, String feedType, String fileType, String prodCreationType,
                                                                                      String channelType, String martId, String tenantId, String vendorId, Map<String, String> messageAdditionalProperties,
                                                                                      boolean isCanada, String uploadedBy, String vertical, Map<String, String> auditHeaders, String requestBody, String offerType, Map<String, String> retinaHeaders) throws ServiceException {
        /*return uploadFileV3(attachments, request, partnerId, sellerId, batchId, orgId, corrId, timestamp, feedType, fileType, prodCreationType, channelType
                ///, martId, tenantId, vendorId, messageAdditionalProperties, isCanada, uploadedBy, vertical, auditHeaders, requestBody, false, null, null, null, null, offerType, retinaHeaders
        );*/
        return null;
    }

    //pnp-timebeing, keeping the old method signature without offerType and retinaHeaders, will remove once all clients are updated to new signature
    public FeedAcknowledgement uploadFileV3(List<Attachment> attachments, HttpServletRequest request, String partnerId) throws ServiceException {
        //return uploadFileV3(attachments, request, partnerId, null, null, null, null, null, null, null, null, null, null, false, null, null, null);
        return null;
    }
                                            //
   /* public com.walmart.partnerapi.model.v30.response.FeedAcknowledgement uploadFileV3(List<Attachment> attachments, HttpServletRequest request, String partnerId, String sellerId, String batchId, String orgId,
                                                                                      String corrId, Long timestamp, String feedType, String fileType, String prodCreationType, String channelType, String martId, String tenantId, String vendorId, Map<String, String> messageAdditionalProperties,
                                                                                      boolean isCanada, String uploadedBy, String vertical, Map<String, String> auditHeaders, String requestBody, boolean isInternational,
                                                                                      ///Mart mart, FeedRoutingDTO feedRoutingDTO, String flowType, PartnerFeedResponse feedResponse, String offerType, Map<String, String> retinaHeaders) throws ServiceException {*/
   /* public FeedAcknowledgement uploadFileV3(List<Attachment> attachments, HttpServletRequest request, String partnerId
            , String sellerId, String batchId, String orgId,
            String corrId, Long timestamp, String feedType, String fileType, String prodCreationType, String channelType,
            String martId, String tenantId, String vendorId, Map<String, String> messageAdditionalProperties,
            boolean isCanada, String uploadedBy, String vertical, Map<String, String> auditHeaders, String requestBody, boolean isInternational
                                            ///,Mart mart, FeedRoutingDTO feedRoutingDTO, String flowType, PartnerFeedResponse feedResponse, String offerType, Map<String, String> retinaHeaders
    ) throws ServiceException {*/

    public FeedAcknowledgement  uploadFileV3_pnp(List<Attachment> attachments, HttpServletRequest request, String partnerId) throws ServiceException {
        ///if (isCanada) checkForValidMart(vendorId, partnerId, orgId, sellerId);

        ///if (isInternational) checkForValidMart(vendorId, partnerId, orgId, sellerId, martId, mart);

        /*if (Simulator.isSimulationCode(corrId)) {
            Simulator.stickyCode(corrId, null);
        }*/


        ///PartnerContext partnerContext = null;
        ///final com.walmart.services.partnerdatareceiver.common.dto.FeedType feedTypeEnum = getFeedType(feedType, com.walmart.services.partnerdatareceiver.common.dto.FeedType.item);
        ///String feedId = getFeedId(feedType, fileType, feedTypeEnum, flowType);
        String feedId ="feed-" + System.currentTimeMillis();
        LOGGER.debug("Feed ID : " + feedId);

        try {
            saveFileToLocal(attachments, feedId);
        } catch (Exception exc) {
            LOGGER.error("*** EXCEPTION *** : " + exc.getMessage());
            /*GatewayError gE = ErrorBuilder.using(GMPErrors.SYSTEM_ERROR).field("PDR-0011").description("").build();
            ServiceException sE = new ServiceException(gE);
            throw sE;*/
            throw new ServiceException("*** EXCEPTION *** : ");
        } finally {
            /*if (corrId != null) {
                Simulator.clear();
            }*/
        }

        /*try {
            if (shouldSaveInBlobStorage(feedId)) {
                blobStorageDAO.save(stagingFilePath + File.separator + feedId, feedId, null);
            } else {
                saveFileToDB(feedId);
            }
        } catch (Exception exception) {
            LOGGER.error("*** EXCEPTION *** : " + exception.getMessage());
            GatewayError gE = ErrorBuilder.using(GMPErrors.SYSTEM_ERROR).field("PDR-0012").description("").build();
            ServiceException sE = new ServiceException(gE);
            throw sE;
        } finally {
            if (corrId != null) {
                Simulator.clear();
            }
        }
        String countryCode = null;
        if (Mart.getMart(martId) != null && Mart.getMart(martId).getMartConfig() != null) {
            countryCode = Mart.getMart(martId).getMartConfig().getDefaultLocale().getCountry();
        }

        try {
            if (StringUtils.isNotBlank(martId)) {
                if (isEnableFeedsMatched(martId, feedType, vendorId)) {
                    partnerContext = partnerCatalogAdapter.getPartnerCatalogContext(vendorId, orgId, countryCode);
                } else {
                    partnerContext = prsAdapterByMart.get(vendorId, partnerId, orgId, sellerId, martId);
                }
            } else {
                partnerContext = prsAdapter.get(vendorId, partnerId, orgId, sellerId);
            }
            sellerId = StringUtils.isEmpty(sellerId) ? partnerContext.getLegacySellerId() : sellerId;
            partnerId = StringUtils.isEmpty(partnerId) ? partnerContext.getPartnerId() : partnerId;

            //If martId from request and martId from partnerContext does not match, then use martId from partnerContext
            martId = (StringUtils.isNotBlank(partnerContext.getMartId())
                    && !StringUtils.equalsIgnoreCase(partnerContext.getMartId(), martId)) ? partnerContext.getMartId() : martId;

            String feedSource = null;
            if (messageAdditionalProperties.containsKey(CommonConstants.DATA_SOURCE)) {
                if (messageAdditionalProperties.get(CommonConstants.DATA_SOURCE) != null && !messageAdditionalProperties.get(CommonConstants.DATA_SOURCE).isEmpty()) {
                    feedSource = messageAdditionalProperties.get(CommonConstants.DATA_SOURCE);
                }
            }
            // default version 3.1 for SUPPLIER_FULL_ITEM and ITEM, although version gets updated in PartnerDataIngestor as a part of feedstatus update
            String version = V_3_1;
            if (feedTypeEnum.name() == "STORE") {
                version = SEIA;
            }

            String feedRoutingJson = null;
            if (feedRoutingDTO != null)
                feedRoutingJson = FeedRoutingUtil.toJsonString(feedRoutingDTO);

            feedStatusUtil.insertFeedStatusRow(feedId, feedType, partnerId != null ? partnerId : vendorId, sellerId, orgId, batchId, corrId, timestamp, "RECEIVED", getUploadedFileName(attachments), channelType, martId, tenantId, version, isNotBlank(partnerContext.getVendorId()) ? partnerContext.getVendorId() : vendorId, feedSource, null, uploadedBy, vertical, auditHeaders, messageAdditionalProperties, null, null, null, 0, 0, feedRoutingJson, offerType);
        } catch (Exception exception) {
            LOGGER.error("*** EXCEPTION *** : " + exception.getMessage());
            GatewayError gE = ErrorBuilder.using(GMPErrors.SYSTEM_ERROR).field("PDR-0013").description("").build();
            ServiceException sE = new ServiceException(gE);
            throw sE;
        } finally {
            if (corrId != null) {
                Simulator.clear();
            }
        }

        if (feedTypeEnum == com.walmart.services.partnerdatareceiver.common.dto.FeedType.FILE_PREPOPULATION) {
            try {
                AdapterRequest adapterRequest = JsonUtil.convertToObject(requestBody, AdapterRequest.class);
                StringJoiner categoryJoiner = new StringJoiner(" : ");
                if (adapterRequest != null && CollectionUtils.isNotEmpty(adapterRequest.getPayload())) {
                    for (Payload payload : adapterRequest.getPayload()) {
                        boolean excludeCategory = categoriesToExclude(adapterRequest.getFlowType(), payload);
                        if (!excludeCategory) {
                            categoryJoiner.add(payload.getCategory());
                        }
                    }
                }

                FeedStatusEntity feedStatusEntity = receiverConfigDAO.get(feedId);
                feedStatusEntity.setFeedItemCategory(categoryJoiner.toString());
                feedStatusEntity.setFeedItemCategoryCount(String.valueOf(adapterRequest.getPayload().size()));
                if (StringUtils.isBlank(feedStatusEntity.getBatch_id()) && StringUtils.isNoneBlank(adapterRequest.getFlowType())) {
                    feedStatusEntity.setBatch_id(adapterRequest.getFlowType());
                }
                receiverConfigDAO.save(feedStatusEntity);
            } catch (Exception e) {
                LOGGER.error("*** EXCEPTION *** : " + e.getMessage());
                GatewayError gE = ErrorBuilder.using(GMPErrors.SYSTEM_ERROR).field("PDR-0013").description("").build();
                ServiceException sE = new ServiceException(gE);
                throw sE;
            }
        }

        try {
            MessageImpl message;
            //Check for the FeedType to determine Kafka Message type
            if (transformationSupportedFeedSet.contains(feedType)) {
                AsyncWorkerAppRequest asyncWorkerAppRequest = new AsyncWorkerAppRequest();
                asyncWorkerAppRequest.withIngestionIdentifiers(new IngestionIdentifiers().withFeedId(feedId));
                asyncWorkerAppRequest.getIngestionIdentifiers().withBatchId(batchId).withPartnerId(partnerId).withSellerId(sellerId).withOrgId(orgId).withMsgType(1).withProdCreationType(prodCreationType).withMartId(martId).withTenantId(tenantId);
                asyncWorkerAppRequest.withFeedTime(timestamp).withCorrelationId(corrId);
                asyncWorkerAppRequest.withAdditionalProperty(PARTNER_CONTEXT, feedStatusUtil.convertToString(partnerContext));
                asyncWorkerAppRequest.withAdditionalProperty(FEED_TYPE, feedType);
                asyncWorkerAppRequest.withAdditionalProperty(REQ_FILE_TYPE, fileType);
                asyncWorkerAppRequest.withAdditionalProperty(CommonConstants.WM_LOCALE_ID, messageAdditionalProperties.get(CommonConstants.WM_LOCALE_ID));
                asyncWorkerAppRequest.withAdditionalProperty(CommonConstants.WM_MART_ID, messageAdditionalProperties.get(CommonConstants.WM_MART_ID));
                asyncWorkerAppRequest.withAdditionalProperty(CommonConstants.WM_ITEM_SETUP_PERSONA, messageAdditionalProperties.get(CommonConstants.WM_ITEM_SETUP_PERSONA));

                if (CommonConstants.CATALOG_PORTING.equalsIgnoreCase(flowType)) {
                    String srcPartnerId = messageAdditionalProperties.get(CommonConstants.SRC_PARTNER_ID);
                    String srcMartId = messageAdditionalProperties.get(CommonConstants.SRC_MART_ID);
                    PartnerContext srcPartnerContext = prsAdapterByMart.get(null, srcPartnerId, null, null, srcMartId);
                    asyncWorkerAppRequest.withAdditionalProperty(SRC_PARTNER_CONTEXT, feedStatusUtil.convertToString(srcPartnerContext));
                }
                if (universalSpecFeedSet.contains(feedType)) {
                    String version = "1.0";
                    String category = (request != null && StringUtils.isNoneBlank(request.getParameter(CommonConstants.CATEGORY))) ? request.getParameter(CommonConstants.CATEGORY) : StringUtils.EMPTY;
                    AdapterRequest adapterRequest = new AdapterRequest().withFlowType(feedType).withVersion(version).withCategory(category);
                    requestBody = com.walmart.services.common.util.JsonUtil.convertToString(adapterRequest);
                }
                asyncWorkerAppRequest.withWorkerRequest(requestBody);

                if (StringUtils.isNotEmpty(uploadedBy))
                    asyncWorkerAppRequest.withAdditionalProperty(FEED_UPLOADED_BY, uploadedBy);
                if (isCanada) asyncWorkerAppRequest.withAdditionalProperty(CANADA_ITEM, isCanada);
                enhanceRequestWithAdditionalAttributes(asyncWorkerAppRequest, messageAdditionalProperties);
                message = new MessageContainer().withContent(feedStatusUtil.convertToString(asyncWorkerAppRequest))
                        .withContentType(MessageContainer.ContentType.JSON)
                        .withName(ASYNC_WORKER_APP_REQUEST).withNamespace(EXCEL_FILE_PREPOPULATION);

            } else {

                PartnerIBValidationRequest partnerIBValidationRequest = new PartnerIBValidationRequest();
                partnerIBValidationRequest.withIngestionIdentifiers(new IngestionIdentifiers().withFeedId(feedId));
                partnerIBValidationRequest.getIngestionIdentifiers().withBatchId(batchId).withPartnerId(partnerId).withSellerId(sellerId).withOrgId(orgId).withMsgType(1).withProdCreationType(prodCreationType).withMartId(martId).withTenantId(tenantId);
                partnerIBValidationRequest.withFeedTime(timestamp).withCorrelationId(corrId);
                partnerIBValidationRequest.withAdditionalProperty(PARTNER_CONTEXT, feedStatusUtil.convertToString(partnerContext));
                partnerIBValidationRequest.withAdditionalProperty(FEED_TYPE, feedType);
                partnerIBValidationRequest.withAdditionalProperty(REQ_FILE_TYPE, fileType);
                partnerIBValidationRequest.withAdditionalProperty(WM_OFFER_TYPE, offerType);
                partnerIBValidationRequest.withAdditionalProperty(CREATED_BY, PDR);
                if (StringUtils.isNotEmpty(uploadedBy))
                    partnerIBValidationRequest.withAdditionalProperty(FEED_UPLOADED_BY, uploadedBy);
                if (isCanada) partnerIBValidationRequest.withAdditionalProperty(CANADA_ITEM, isCanada);
                if (isInternational)
                    partnerIBValidationRequest.withAdditionalProperty(INTERNATIONAL_ITEM, isInternational);
                populateIBMessageWithProcessModeAndSubset(partnerIBValidationRequest, messageAdditionalProperties);
                message = getFeedMessageFromRequest(partnerIBValidationRequest);
                updateMessageNamespace(message, feedType);
            }
            message.setVersion("v1");
            commonAuditUtil.populateAuditInformatonFromMap(message, auditHeaders);
            String json = feedStatusUtil.convertToString(message);

            //add kafka attributes
            if (retinaHeaders != null && retinaHeaders.size() > 0) {
                retinaHeaders = RetinaAttributesUtil.getRetinaHeadersAttributesMap(partnerContext, retinaHeaders, feedId, feedType, null);
            }

            try {
                if (feedRoutingDTO != null && feedRoutingDTO.getTargetList().size() > 0) {
                    feedRoutingDTO.getData().put("feedId", feedId);
                    feedRoutingUtil.applyFeedRoutingTarget(feedRoutingDTO, feedId, json, feedResponse, retinaHeaders);
                } else {
                    parserProducer.sendMessage(feedId, json, retinaHeaders);
                }
                long timeout = 0;

                if (!Mart.WALMART_CA.equals(Mart.getMart(martId)) && !ignoreBigBenFeedTypeList.contains(feedType)) {
                    timeout = getTimeoutValue(feedType, feedTypeEnum);
                    eventSchedulerProducer.sendMessage(schedulerTopic, feedId, feedType, timeout);
                }

            } catch (FeedRoutingException e) {
                feedStatusUtil.updateSystemError(feedId, "PDR-0016", e.getMessage());
            } catch (Exception exception) {
                feedStatusUtil.updateSystemError(feedId, "PDR-0014", INTERNAL_SERVER_ERROR);
            }

        } catch (Exception exception) {
            LOGGER.error("*** EXCEPTION *** : " + exception.getMessage());
            GatewayError gE = ErrorBuilder.using(GMPErrors.SYSTEM_ERROR).field("PDR-0014").description("").build();
            ServiceException sE = new ServiceException(gE);
            throw sE;
        } finally {
            if (corrId != null) {
                Simulator.clear();
            }
        }

        // ROHIT - DELETE FILE FROM LOCAL START
        try {
            File file = new File(stagingFilePath + File.separator + feedId);
            if (file.delete()) {
                LOGGER.debug("Feed ID : " + "Local File DELETED");
            } else {
                LOGGER.debug("Feed ID : " + "Local File Delete FAILED");
            }
        } catch (Exception exception) {
            LOGGER.error("*** EXCEPTION *** : " + exception.getMessage());
        } finally {
            if (corrId != null) {
                Simulator.clear();
            }
        }

        if (corrId != null) {
            Simulator.clear();
        }
        // ROHIT - DELETE FILE FROM LOCAL END

        com.walmart.partnerapi.model.v30.response.FeedAcknowledgement feedAcknowledgement = new com.walmart.partnerapi.model.v30.response.FeedAcknowledgement();
        feedAcknowledgement.setFeedId(feedId);*/

        FeedAcknowledgement feedAcknowledgement = new FeedAcknowledgement();
        feedAcknowledgement.setFeedId(feedId);
        return feedAcknowledgement;
    }



    /// //


    public void saveFileToLocal(List<Attachment> attachments, String feedId) throws Exception
    {
        String  stagingFilePath = "//Users//puneetpant//temp//data-receiver//staging";
        for (Attachment attachment : attachments)
        {
            DataHandler handler = attachment.getDataHandler();
            try {
                InputStream stream = handler.getInputStream();
                OutputStream out = new FileOutputStream(new File(stagingFilePath + File.separator + feedId));
                int read = 0;
                byte[] bytes = new byte[1024];
                while ((read = stream.read(bytes)) != -1)
                {
                    out.write(bytes, 0, read);
                }
                stream.close();
                out.flush();
                out.close();
            } catch (Exception exception) {
                throw new Exception(exception.getMessage());
            }
        }
    }

}//end-class
