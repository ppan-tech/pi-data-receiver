package com.dshades.services.api;

import com.dshades.services.exceptions.ServiceException;
import com.dshades.services.common.dto.FeedAcknowledgement;
import jakarta.ws.rs.*;

/*import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Produces;
*/
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.QueryParam;


import org.apache.cxf.jaxrs.ext.multipart.Attachment;

import java.util.List;

@Path("/receiver")
public interface DataReceiverService {

    @POST
    @Path("/feeds")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    //public com.pimart.partnerapi.model.v30.response.FeedAcknowledgement uploadFeedAsAttachment(List<Attachment> attachments,
    public FeedAcknowledgement uploadFeedAsAttachment(List<Attachment> attachments,
                                                      @Context HttpHeaders httpHeaders,
                                                      @Context HttpServletRequest request,
                                                      @QueryParam("partnerId") String partnerId) throws ServiceException;
/*                                                                                             (  ,
                                                                                               @QueryParam("sellerId") String sellerId,
                                                                                               @QueryParam("batchId") String batchId,
                                                                                               @QueryParam("feedType")@DefaultValue("item") String feedType,
                                                                                               @QueryParam("orgId") String orgId,
                                                                                               @QueryParam("martId") String martId,
                                                                                               @QueryParam("vendorId") String vendorId,
                                                                                               @QueryParam("shipNode") String shipNod,
                                                                                               @QueryParam("uploadedBy") String uploadedBy) throws Exception;


*/
    /*

    @POST
    @Path("/feeds")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public com.pmart.partnerapi.model.v30.response.FeedAcknowledgement uploadFeedAsBody(InputStream inputStream,
                                                                                        @Context HttpHeaders httpHeaders,
                                                                                        @Context HttpServletRequest request,
                                                                                        @QueryParam("partnerId") String partnerId,
                                                                                        @QueryParam("sellerId") String sellerId,
                                                                                        @QueryParam("batchId") String batchId,
                                                                                        @QueryParam("feedType")@DefaultValue("item") String feedType,
                                                                                        @QueryParam("orgId") String orgId,
                                                                                        @QueryParam("martId") String martId,
                                                                                        @QueryParam("vendorId") String vendorId,
                                                                                        @QueryParam("shipNode") String shipNod,
                                                                                        @QueryParam("uploadedBy") String uploadedBy) throws Exception;


    @GET
    @Path("/file/{feedId}")
    @Produces({MediaType.APPLICATION_OCTET_STREAM})
    public Response getReportFile(@PathParam("feedId") String feedId);


    @GET
    @Path("/file/{feedId}/asset")
    @Produces({MediaType.APPLICATION_OCTET_STREAM})
    public Response getAssetFile(@PathParam("feedId") String feedId);






    @POST
    @Path("/validateItem")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Response validateItem(@QueryParam("partnerId") String partnerId,
                                 @QueryParam("sellerId") String sellerId,
                                 InputStream inputStream,
                                 @QueryParam("orgId") String orgId,
                                 @QueryParam("vendorId") String vendorId,
                                 @Context HttpServletRequest request) throws Exception;



    @GET
    @Path("/feederrors/{feedId}")
    @Produces({ MediaType.APPLICATION_OCTET_STREAM })
    public Response downloadErrorFile(@PathParam("feedId") String feedId,
                                      @DefaultValue("false") @QueryParam("includeSuccessSku") boolean includeSuccessSku);



    @POST
    @Path("/feed/{feedId}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces({MediaType.APPLICATION_JSON})
    public Response reSaveFeed(@QueryParam("userId") String userId,
                               @PathParam("feedId") String feedId,
                               @DefaultValue("save") @QueryParam("op") String op) throws Exception;



*/


   /* @GET
    @Path("/{name}")
    @Produces(MediaType.APPLICATION_JSON)
    Greeting sayReceiver(@PathParam("name") String name);*/
}
