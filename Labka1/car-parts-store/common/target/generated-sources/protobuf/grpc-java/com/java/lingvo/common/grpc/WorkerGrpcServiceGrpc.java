package com.java.lingvo.common.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * Сам сервіс (інтерфейс), який буде обробляти ці запити
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.62.2)",
    comments = "Source: worker_service.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class WorkerGrpcServiceGrpc {

  private WorkerGrpcServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "WorkerGrpcService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.java.lingvo.common.grpc.UserStatusRequest,
      com.java.lingvo.common.grpc.UserStatusResponse> getGetUserStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetUserStatus",
      requestType = com.java.lingvo.common.grpc.UserStatusRequest.class,
      responseType = com.java.lingvo.common.grpc.UserStatusResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.java.lingvo.common.grpc.UserStatusRequest,
      com.java.lingvo.common.grpc.UserStatusResponse> getGetUserStatusMethod() {
    io.grpc.MethodDescriptor<com.java.lingvo.common.grpc.UserStatusRequest, com.java.lingvo.common.grpc.UserStatusResponse> getGetUserStatusMethod;
    if ((getGetUserStatusMethod = WorkerGrpcServiceGrpc.getGetUserStatusMethod) == null) {
      synchronized (WorkerGrpcServiceGrpc.class) {
        if ((getGetUserStatusMethod = WorkerGrpcServiceGrpc.getGetUserStatusMethod) == null) {
          WorkerGrpcServiceGrpc.getGetUserStatusMethod = getGetUserStatusMethod =
              io.grpc.MethodDescriptor.<com.java.lingvo.common.grpc.UserStatusRequest, com.java.lingvo.common.grpc.UserStatusResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetUserStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.java.lingvo.common.grpc.UserStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.java.lingvo.common.grpc.UserStatusResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkerGrpcServiceMethodDescriptorSupplier("GetUserStatus"))
              .build();
        }
      }
    }
    return getGetUserStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.java.lingvo.common.grpc.WordStatsRequest,
      com.java.lingvo.common.grpc.WordStatsResponse> getGetWordStatsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetWordStats",
      requestType = com.java.lingvo.common.grpc.WordStatsRequest.class,
      responseType = com.java.lingvo.common.grpc.WordStatsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.java.lingvo.common.grpc.WordStatsRequest,
      com.java.lingvo.common.grpc.WordStatsResponse> getGetWordStatsMethod() {
    io.grpc.MethodDescriptor<com.java.lingvo.common.grpc.WordStatsRequest, com.java.lingvo.common.grpc.WordStatsResponse> getGetWordStatsMethod;
    if ((getGetWordStatsMethod = WorkerGrpcServiceGrpc.getGetWordStatsMethod) == null) {
      synchronized (WorkerGrpcServiceGrpc.class) {
        if ((getGetWordStatsMethod = WorkerGrpcServiceGrpc.getGetWordStatsMethod) == null) {
          WorkerGrpcServiceGrpc.getGetWordStatsMethod = getGetWordStatsMethod =
              io.grpc.MethodDescriptor.<com.java.lingvo.common.grpc.WordStatsRequest, com.java.lingvo.common.grpc.WordStatsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetWordStats"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.java.lingvo.common.grpc.WordStatsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.java.lingvo.common.grpc.WordStatsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkerGrpcServiceMethodDescriptorSupplier("GetWordStats"))
              .build();
        }
      }
    }
    return getGetWordStatsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.java.lingvo.common.grpc.ReminderLimitRequest,
      com.java.lingvo.common.grpc.ReminderLimitResponse> getCheckReminderLimitMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CheckReminderLimit",
      requestType = com.java.lingvo.common.grpc.ReminderLimitRequest.class,
      responseType = com.java.lingvo.common.grpc.ReminderLimitResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.java.lingvo.common.grpc.ReminderLimitRequest,
      com.java.lingvo.common.grpc.ReminderLimitResponse> getCheckReminderLimitMethod() {
    io.grpc.MethodDescriptor<com.java.lingvo.common.grpc.ReminderLimitRequest, com.java.lingvo.common.grpc.ReminderLimitResponse> getCheckReminderLimitMethod;
    if ((getCheckReminderLimitMethod = WorkerGrpcServiceGrpc.getCheckReminderLimitMethod) == null) {
      synchronized (WorkerGrpcServiceGrpc.class) {
        if ((getCheckReminderLimitMethod = WorkerGrpcServiceGrpc.getCheckReminderLimitMethod) == null) {
          WorkerGrpcServiceGrpc.getCheckReminderLimitMethod = getCheckReminderLimitMethod =
              io.grpc.MethodDescriptor.<com.java.lingvo.common.grpc.ReminderLimitRequest, com.java.lingvo.common.grpc.ReminderLimitResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CheckReminderLimit"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.java.lingvo.common.grpc.ReminderLimitRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.java.lingvo.common.grpc.ReminderLimitResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkerGrpcServiceMethodDescriptorSupplier("CheckReminderLimit"))
              .build();
        }
      }
    }
    return getCheckReminderLimitMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static WorkerGrpcServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WorkerGrpcServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WorkerGrpcServiceStub>() {
        @java.lang.Override
        public WorkerGrpcServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WorkerGrpcServiceStub(channel, callOptions);
        }
      };
    return WorkerGrpcServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static WorkerGrpcServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WorkerGrpcServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WorkerGrpcServiceBlockingStub>() {
        @java.lang.Override
        public WorkerGrpcServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WorkerGrpcServiceBlockingStub(channel, callOptions);
        }
      };
    return WorkerGrpcServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static WorkerGrpcServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WorkerGrpcServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WorkerGrpcServiceFutureStub>() {
        @java.lang.Override
        public WorkerGrpcServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WorkerGrpcServiceFutureStub(channel, callOptions);
        }
      };
    return WorkerGrpcServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * Сам сервіс (інтерфейс), який буде обробляти ці запити
   * </pre>
   */
  public interface AsyncService {

    /**
     */
    default void getUserStatus(com.java.lingvo.common.grpc.UserStatusRequest request,
        io.grpc.stub.StreamObserver<com.java.lingvo.common.grpc.UserStatusResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetUserStatusMethod(), responseObserver);
    }

    /**
     */
    default void getWordStats(com.java.lingvo.common.grpc.WordStatsRequest request,
        io.grpc.stub.StreamObserver<com.java.lingvo.common.grpc.WordStatsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetWordStatsMethod(), responseObserver);
    }

    /**
     */
    default void checkReminderLimit(com.java.lingvo.common.grpc.ReminderLimitRequest request,
        io.grpc.stub.StreamObserver<com.java.lingvo.common.grpc.ReminderLimitResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCheckReminderLimitMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service WorkerGrpcService.
   * <pre>
   * Сам сервіс (інтерфейс), який буде обробляти ці запити
   * </pre>
   */
  public static abstract class WorkerGrpcServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return WorkerGrpcServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service WorkerGrpcService.
   * <pre>
   * Сам сервіс (інтерфейс), який буде обробляти ці запити
   * </pre>
   */
  public static final class WorkerGrpcServiceStub
      extends io.grpc.stub.AbstractAsyncStub<WorkerGrpcServiceStub> {
    private WorkerGrpcServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WorkerGrpcServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WorkerGrpcServiceStub(channel, callOptions);
    }

    /**
     */
    public void getUserStatus(com.java.lingvo.common.grpc.UserStatusRequest request,
        io.grpc.stub.StreamObserver<com.java.lingvo.common.grpc.UserStatusResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetUserStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getWordStats(com.java.lingvo.common.grpc.WordStatsRequest request,
        io.grpc.stub.StreamObserver<com.java.lingvo.common.grpc.WordStatsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetWordStatsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void checkReminderLimit(com.java.lingvo.common.grpc.ReminderLimitRequest request,
        io.grpc.stub.StreamObserver<com.java.lingvo.common.grpc.ReminderLimitResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCheckReminderLimitMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service WorkerGrpcService.
   * <pre>
   * Сам сервіс (інтерфейс), який буде обробляти ці запити
   * </pre>
   */
  public static final class WorkerGrpcServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<WorkerGrpcServiceBlockingStub> {
    private WorkerGrpcServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WorkerGrpcServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WorkerGrpcServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.java.lingvo.common.grpc.UserStatusResponse getUserStatus(com.java.lingvo.common.grpc.UserStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetUserStatusMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.java.lingvo.common.grpc.WordStatsResponse getWordStats(com.java.lingvo.common.grpc.WordStatsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetWordStatsMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.java.lingvo.common.grpc.ReminderLimitResponse checkReminderLimit(com.java.lingvo.common.grpc.ReminderLimitRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCheckReminderLimitMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service WorkerGrpcService.
   * <pre>
   * Сам сервіс (інтерфейс), який буде обробляти ці запити
   * </pre>
   */
  public static final class WorkerGrpcServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<WorkerGrpcServiceFutureStub> {
    private WorkerGrpcServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WorkerGrpcServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WorkerGrpcServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.java.lingvo.common.grpc.UserStatusResponse> getUserStatus(
        com.java.lingvo.common.grpc.UserStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetUserStatusMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.java.lingvo.common.grpc.WordStatsResponse> getWordStats(
        com.java.lingvo.common.grpc.WordStatsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetWordStatsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.java.lingvo.common.grpc.ReminderLimitResponse> checkReminderLimit(
        com.java.lingvo.common.grpc.ReminderLimitRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCheckReminderLimitMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_USER_STATUS = 0;
  private static final int METHODID_GET_WORD_STATS = 1;
  private static final int METHODID_CHECK_REMINDER_LIMIT = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_USER_STATUS:
          serviceImpl.getUserStatus((com.java.lingvo.common.grpc.UserStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.java.lingvo.common.grpc.UserStatusResponse>) responseObserver);
          break;
        case METHODID_GET_WORD_STATS:
          serviceImpl.getWordStats((com.java.lingvo.common.grpc.WordStatsRequest) request,
              (io.grpc.stub.StreamObserver<com.java.lingvo.common.grpc.WordStatsResponse>) responseObserver);
          break;
        case METHODID_CHECK_REMINDER_LIMIT:
          serviceImpl.checkReminderLimit((com.java.lingvo.common.grpc.ReminderLimitRequest) request,
              (io.grpc.stub.StreamObserver<com.java.lingvo.common.grpc.ReminderLimitResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getGetUserStatusMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.java.lingvo.common.grpc.UserStatusRequest,
              com.java.lingvo.common.grpc.UserStatusResponse>(
                service, METHODID_GET_USER_STATUS)))
        .addMethod(
          getGetWordStatsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.java.lingvo.common.grpc.WordStatsRequest,
              com.java.lingvo.common.grpc.WordStatsResponse>(
                service, METHODID_GET_WORD_STATS)))
        .addMethod(
          getCheckReminderLimitMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.java.lingvo.common.grpc.ReminderLimitRequest,
              com.java.lingvo.common.grpc.ReminderLimitResponse>(
                service, METHODID_CHECK_REMINDER_LIMIT)))
        .build();
  }

  private static abstract class WorkerGrpcServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    WorkerGrpcServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.java.lingvo.common.grpc.WorkerServiceProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("WorkerGrpcService");
    }
  }

  private static final class WorkerGrpcServiceFileDescriptorSupplier
      extends WorkerGrpcServiceBaseDescriptorSupplier {
    WorkerGrpcServiceFileDescriptorSupplier() {}
  }

  private static final class WorkerGrpcServiceMethodDescriptorSupplier
      extends WorkerGrpcServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    WorkerGrpcServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (WorkerGrpcServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new WorkerGrpcServiceFileDescriptorSupplier())
              .addMethod(getGetUserStatusMethod())
              .addMethod(getGetWordStatsMethod())
              .addMethod(getCheckReminderLimitMethod())
              .build();
        }
      }
    }
    return result;
  }
}
