package com.dshades.services.api;

import com.dshades.services.common.dto.FeedAcknowledgement;
import com.dshades.services.exceptions.ServiceException;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;

import java.util.List;

public interface DataIngestionManager {

    public FeedAcknowledgement uploadFileV3_pnp(List<Attachment> attachments, HttpServletRequest request, String partnerId) throws ServiceException;
}
