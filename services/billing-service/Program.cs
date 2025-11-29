using System.ServiceModel;
using System.ServiceModel.Channels;
using System.Text;
using BillingService.Services;
using Microsoft.AspNetCore.Builder;
using SoapCore;

var builder = WebApplication.CreateBuilder(args);
builder.Services.AddControllers();
builder.Services.AddSoapCore();
builder.Services.AddSingleton<IBillingService, BillingService.Services.BillingService>();

var app = builder.Build();
app.UseRouting();

SoapEndpointExtensions.UseSoapEndpoint<IBillingService>(
    (IApplicationBuilder)app,
    "/BillingService.svc",
    new SoapEncoderOptions { WriteEncoding = Encoding.UTF8, MessageVersion = MessageVersion.Soap11 },
    SoapSerializer.DataContractSerializer);

app.MapGet("/health", () => Results.Json(new { service = "billing-service", status = "UP" }));

app.Run("http://0.0.0.0:8083");